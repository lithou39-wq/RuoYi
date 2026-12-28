package org.dromara.controller;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.web.core.BaseController;
import org.dromara.common.core.service.DictService;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.domain.VTikt;
import org.dromara.domain.vo.VTiktExportVo;
import org.dromara.domain.vo.VTiktVo;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.mapper.VTiktMapper;
import org.dromara.service.IVTiktService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

/**
 * 特殊作业票统计报表
 *
 * @author Lion Li
 * @date 2026-04-21
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/tikt/tiktCount")
public class TiktCountController extends BaseController {

    private final VTiktMapper vTiktMapper;
    private final IVTiktService vTiktService;
    private final DictService dictService;

    private static final String DICT_TYPE = "prev_risk_unit_special_work_type";

    /**
     * 获取作业票分页列表
     */
    @GetMapping("/list")
    public TableDataInfo<VTiktVo> list(VTiktVo vo, PageQuery pageQuery) {
        return vTiktService.queryPageList(vo, pageQuery);
    }

    /**
     * 获取作业票统计数据 (基于视图 v_tikt)
     *
     * 已开票：未删除的全部作业
     * 作业前：非删除的全部作业状态【未签发】
     * 作业中：非删除的全部作业状态【已签发】
     * 已关票：非删除的全部作业状态【已验收】
     * 超期未关票：非删除的全部作业票当前时间大于结束时间
     *
     * @param beginTime 开始时间 (yyyy-MM-dd)
     * @param endTime   结束时间 (yyyy-MM-dd)
     */
    @GetMapping("/getStatistics")
    public R<Map<String, Object>> getStatistics(String beginTime, String endTime, String type) {
        Date start = DateUtil.beginOfDay(DateUtil.parse(beginTime));
        Date end = DateUtil.endOfDay(DateUtil.parse(endTime));
        Date now = new Date();

        // 1. 获取字典映射与全部数据
        Map<String, String> dictMap = dictService.getAllDictByDictType(DICT_TYPE);
        List<VTikt> list = vTiktMapper.selectList(new LambdaQueryWrapper<VTikt>()
            .between(VTikt::getApplicantDate, start, end).eq(VTikt::getDelFlag, 0));

        // 2. 初始化统计对象
        StatsTotal totalStats = new StatsTotal();
        // 进行中详情: 名称 -> 数量
        Map<String, Long> inWorkDetail = new LinkedHashMap<>();
        for (String name : dictMap.values()) {
            inWorkDetail.put(name, 0L);
        }

        // 3. 趋势分析准备: 时间维度 -> { 类型名称 -> 数量 }
        String pattern = "yy-MM-dd";
        boolean isMonthly = "近半年".equals(type) || "近一年".equals(type);
        if (isMonthly) {
            pattern = "yy-MM";
        }

        Map<String, Map<String, Long>> trendStats = new LinkedHashMap<>();
        DateTime temp = isMonthly ? DateUtil.beginOfMonth(start) : DateUtil.beginOfDay(start);
        DateTime endNode = isMonthly ? DateUtil.beginOfMonth(end) : DateUtil.beginOfDay(end);
        while (temp.isBeforeOrEquals(endNode)) {
            String timeStr = DateUtil.format(temp, pattern);
            Map<String, Long> timeMap = new HashMap<>();
            for (String name : dictMap.values()) {
                timeMap.put(name, 0L);
            }
            trendStats.put(timeStr, timeMap);
            temp = isMonthly ? DateUtil.offsetMonth(temp, 1) : DateUtil.offsetDay(temp, 1);
        }

        // 4. 遍历数据进行统计
        for (VTikt ticket : list) {
            String typeName = dictMap.getOrDefault(String.valueOf(ticket.getTicketType()), "其他");
            Integer status = ticket.getTicketStatus();

            // 总状态统计
            totalStats.totalInvoiced++;
            if (status == 0) {
                totalStats.preWork++;
            } else if (status == 1) {
                totalStats.inWork++;
                // 累加对应类型的“作业中”数量
                inWorkDetail.put(typeName, inWorkDetail.getOrDefault(typeName, 0L) + 1);
            } else if (status == 3) {
                totalStats.closed++;
            }

            // 超期未关票：状态非已验收 且 当前时间 > 结束时间
            if (status != 3 && ticket.getEndTime() != null && now.after(ticket.getEndTime())) {
                totalStats.overdue++;
            }

            // 趋势统计 (按申请时间)
            if (ticket.getApplicantDate() != null) {
                String timeStr = DateUtil.format(ticket.getApplicantDate(), pattern);
                if (trendStats.containsKey(timeStr)) {
                    Map<String, Long> typeCounts = trendStats.get(timeStr);
                    typeCounts.put(typeName, typeCounts.getOrDefault(typeName, 0L) + 1);
                }
            }
        }

        // 5. 组装结果
        Map<String, Object> result = new HashMap<>();

        // (1) 作业状态
        Map<String, Long> statusCount = new LinkedHashMap<>();
        statusCount.put("已开票", totalStats.totalInvoiced);
        statusCount.put("作业前", totalStats.preWork);
        statusCount.put("作业中", totalStats.inWork);
        statusCount.put("已关票", totalStats.closed);
        statusCount.put("超期未关票", totalStats.overdue);
        result.put("statusCount", statusCount);

        // (2) 进行中详情
        result.put("inWorkStats", inWorkDetail);

        // (3) 趋势图
        List<Map<String, Object>> trendCombined = new ArrayList<>();
        List<Map<String, Object>> trendIndividual = new ArrayList<>();
        for (Map.Entry<String, Map<String, Long>> entry : trendStats.entrySet()) {
            String timeStr = entry.getKey();
            Map<String, Long> counts = entry.getValue();
            long total = counts.values().stream().mapToLong(Long::longValue).sum();

            Map<String, Object> cItem = new HashMap<>();
            cItem.put("date", timeStr);
            cItem.put("count", total);
            trendCombined.add(cItem);

            Map<String, Object> iItem = new HashMap<>();
            iItem.put("date", timeStr);
            iItem.putAll(counts);
            trendIndividual.add(iItem);
        }
        result.put("trendCombined", trendCombined);
        result.put("trendIndividual", trendIndividual);

        // (4) 作业票证详情
        List<VTiktVo> voList = MapstructUtils.convert(list, VTiktVo.class);
        vTiktService.fillExtraFields(voList);
        result.put("ticketDetails", voList);

        return R.ok(result);
    }

    /**
     * 导出作业票详情列表
     */
    @Log(title = "作业票详情导出", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(String beginTime, String endTime, HttpServletResponse response) {
        Date start = DateUtil.beginOfDay(DateUtil.parse(beginTime));
        Date end = DateUtil.endOfDay(DateUtil.parse(endTime));

        // 1. 获取数据
        List<VTikt> list = vTiktMapper.selectList(new LambdaQueryWrapper<VTikt>()
            .between(VTikt::getApplicantDate, start, end).eq(VTikt::getDelFlag, 0));
        List<VTiktVo> voList = MapstructUtils.convert(list, VTiktVo.class);
        vTiktService.fillExtraFields(voList);

        // 2. 转换为导出对象并填充序号和类型名
        List<VTiktExportVo> exportList = new ArrayList<>();
        for (int i = 0; i < voList.size(); i++) {
            VTiktVo vo = voList.get(i);
            VTiktExportVo exportVo = new VTiktExportVo();
            exportVo.setSerialNumber(i + 1);
            exportVo.setTicketTypeName(dictService.getDictLabel(DICT_TYPE, String.valueOf(vo.getTicketType())));
            exportVo.setTicketNo(vo.getTicketNo());
            exportVo.setApplicantDeptName(vo.getApplicantDeptName());
            exportVo.setWorkerName(vo.getWorkerName());
            exportVo.setWorkContent(vo.getWorkContent());
            exportVo.setWorkLocation(vo.getWorkLocation());
            exportList.add(exportVo);
        }

        // 3. 执行导出
        ExcelUtil.exportExcel(exportList, "作业票报表", VTiktExportVo.class, response);
    }

    private static class StatsTotal {
        long totalInvoiced = 0;
        long preWork = 0;
        long inWork = 0;
        long closed = 0;
        long overdue = 0;
    }
}
