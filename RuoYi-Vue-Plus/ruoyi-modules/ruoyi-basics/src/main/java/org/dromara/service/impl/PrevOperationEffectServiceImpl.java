package org.dromara.service.impl;

import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.service.DictService;
import org.dromara.domain.vo.BaseDangerVo;
import org.dromara.domain.vo.PrevRiskEventVo;
import org.springframework.stereotype.Service;
import org.dromara.domain.bo.PrevOperationEffectBo;
import org.dromara.domain.vo.PrevOperationEffectVo;
import org.dromara.domain.PrevOperationEffect;
import org.dromara.mapper.PrevOperationEffectMapper;
import org.dromara.service.IPrevOperationEffectService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 双重预防机制运行效果得分Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-18
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PrevOperationEffectServiceImpl implements IPrevOperationEffectService {

    private final PrevOperationEffectMapper baseMapper;
    private final org.springframework.jdbc.core.JdbcTemplate jdbcTemplate;
    private final DictService dictService;

    /**
     * 查询双重预防机制运行效果得分
     *
     * @param id 主键
     * @return 双重预防机制运行效果得分
     */
    @Override
    public PrevOperationEffectVo queryById(Long id){
        PrevOperationEffectVo prevOperationEffectVo = baseMapper.selectVoById(id);
        fillExtraFields(prevOperationEffectVo);
        return prevOperationEffectVo;
    }

    /**
     * 获取大屏实时动态分析数据（无关每周快照）
     */
    @Override
    public org.dromara.domain.vo.DashboardOperationVo getRealTimeDashboard(String tenantId) {
        org.dromara.domain.vo.DashboardOperationVo vo = new org.dromara.domain.vo.DashboardOperationVo();
        if (tenantId == null) {
            throw new ServiceException("租客id不能为空");
        }
        // 风险管控清单
        vo.setFacilityCount(jdbcTemplate.queryForObject("SELECT COUNT(*) FROM prev_risk_object WHERE del_flag = 0 AND tenant_id = ?", Long.class, tenantId));
        vo.setAnalysisUnitCount(jdbcTemplate.queryForObject("SELECT COUNT(*) FROM prev_risk_unit WHERE del_flag = 0 AND tenant_id = ?", Long.class, tenantId));
        vo.setTaskCount(jdbcTemplate.queryForObject("SELECT COUNT(*) FROM prev_risk_task WHERE del_flag = 0 AND tenant_id = ?", Long.class, tenantId));
        vo.setRiskEventCount(jdbcTemplate.queryForObject("SELECT COUNT(*) FROM prev_risk_event WHERE del_flag = 0 AND tenant_id = ?", Long.class, tenantId));
        vo.setMeasureCount(jdbcTemplate.queryForObject("SELECT COUNT(*) FROM prev_risk_event_measures WHERE del_flag = 0 AND tenant_id = ?", Long.class, tenantId));

        // 隐患治理
        Long totalDanger = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM prev_danger_trouble WHERE del_flag = 0 AND tenant_id = ?", Long.class, tenantId);
        Long acceptedDanger = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM prev_danger_trouble WHERE del_flag = 0 AND danger_state = 9 AND tenant_id = ?", Long.class, tenantId);
        vo.setTotalDangerCount(totalDanger);
        vo.setAcceptedDangerCount(acceptedDanger);
        vo.setDangerRectificationRate(totalDanger == null || totalDanger == 0 ? 100.0 : ((double) acceptedDanger / totalDanger) * 100.0);

        vo.setGeneralDangerCount(jdbcTemplate.queryForObject("SELECT COUNT(*) FROM prev_danger_trouble WHERE del_flag = 0 AND danger_level = 0 AND tenant_id = ?", Long.class, tenantId));
        vo.setMajorDangerCount(jdbcTemplate.queryForObject("SELECT COUNT(*) FROM prev_danger_trouble WHERE del_flag = 0 AND danger_level = 1 AND tenant_id = ?", Long.class, tenantId));
        vo.setThisMonthDangerCount(jdbcTemplate.queryForObject("SELECT COUNT(*) FROM prev_danger_trouble WHERE del_flag = 0 AND DATE_FORMAT(regist_time, '%Y-%m') = DATE_FORMAT(NOW(), '%Y-%m') AND tenant_id = ?", Long.class, tenantId));
        vo.setPendingRectificationCount(jdbcTemplate.queryForObject("SELECT COUNT(*) FROM prev_danger_trouble WHERE del_flag = 0 AND danger_state != 9 AND tenant_id = ?", Long.class, tenantId));
        vo.setPendingMajorDangerCount(jdbcTemplate.queryForObject("SELECT COUNT(*) FROM prev_danger_trouble WHERE del_flag = 0 AND danger_state != 9 AND danger_level = 1 AND tenant_id = ?", Long.class, tenantId));
        vo.setOverdueDangerCount(jdbcTemplate.queryForObject("SELECT COUNT(*) FROM prev_danger_trouble WHERE del_flag = 0 AND danger_state != 9 AND danger_manage_deadline IS NOT NULL AND danger_manage_deadline < NOW() AND tenant_id = ?", Long.class, tenantId));

        // 重大危险源包保责任隐患总数 (包含主/技术/操作等特殊包保角色排查出的重点隐患)
        vo.setDutyDangerCount(jdbcTemplate.queryForObject("SELECT COUNT(*) FROM prev_danger_trouble WHERE del_flag = 0 AND hazard_category IN (1, 2, 3) AND tenant_id = ?", Long.class, tenantId));

        // 隐患治理趋势 (近12个月)
        String trendSql =
            "SELECT " +
            "    v.month, " +
            "    COUNT(CASE WHEN DATE_FORMAT(d.regist_time, '%Y-%m') = v.month THEN d.id END) AS newCount, " +
            "    COUNT(CASE WHEN d.danger_state = 9 AND DATE_FORMAT(d.check_accept_time, '%Y-%m') = v.month THEN d.id END) AS acceptedCount " +
            "FROM (" +
            "    SELECT DATE_FORMAT(DATE_SUB(NOW(), INTERVAL n MONTH), '%Y-%m') AS month " +
            "    FROM (SELECT 0 AS n UNION ALL SELECT 1 UNION ALL SELECT 2 UNION ALL SELECT 3 UNION ALL SELECT 4 UNION ALL SELECT 5 UNION ALL SELECT 6 UNION ALL SELECT 7 UNION ALL SELECT 8 UNION ALL SELECT 9 UNION ALL SELECT 10 UNION ALL SELECT 11) m" +
            ") v " +
            "LEFT JOIN prev_danger_trouble d ON d.del_flag = 0 AND d.tenant_id = ? AND d.regist_time >= DATE_SUB(NOW(), INTERVAL 12 MONTH) " +
            "GROUP BY v.month ORDER BY v.month ASC";

        List<Map<String, Object>> trendRows = jdbcTemplate.queryForList(trendSql, tenantId);
        List<org.dromara.domain.vo.DashboardOperationVo.DangerTrendVo> trendList = new java.util.ArrayList<>();
        for (Map<String, Object> r : trendRows) {
            org.dromara.domain.vo.DashboardOperationVo.DangerTrendVo tv = new org.dromara.domain.vo.DashboardOperationVo.DangerTrendVo();
            tv.setMonth((String) r.get("month"));
            tv.setNewCount(((Number) r.get("newCount")).longValue());
            tv.setAcceptedCount(((Number) r.get("acceptedCount")).longValue());
            trendList.add(tv);
        }
        vo.setTrendList(trendList);

        // 重大危险源列表
        String hazardSql = "SELECT id, hazard_name, level_code, responsible, technical, operation FROM base_danger WHERE del_flag = 0 AND tenant_id = ?";
        List<Map<String, Object>> hazardRows = jdbcTemplate.queryForList(hazardSql, tenantId);
        List<BaseDangerVo> majorHazardList = new java.util.ArrayList<>();
        for (Map<String, Object> r : hazardRows) {
            BaseDangerVo hv = new BaseDangerVo();
            hv.setId(Long.valueOf(r.get("id").toString()));
            hv.setHazardName(r.get("hazard_name") != null ? r.get("hazard_name").toString() : "");
            hv.setLevelCode(r.get("level_code") != null ? Long.valueOf(r.get("level_code").toString()) : null);
            if (hv.getLevelCode() != null) {
                hv.setLevelName(dictService.getDictLabel("base_danger_level_code", hv.getLevelCode().toString()));
            }
            hv.setResponsible(r.get("responsible") != null ? r.get("responsible").toString() : "");
            hv.setTechnical(r.get("technical") != null ? r.get("technical").toString() : "");
            hv.setOperation(r.get("operation") != null ? r.get("operation").toString() : "");
            majorHazardList.add(hv);
        }
        vo.setMajorHazardList(majorHazardList);

        return vo;
    }

    /**
     * 分页查询双重预防机制运行效果得分列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 双重预防机制运行效果得分分页列表
     */
    @Override
    public TableDataInfo<PrevOperationEffectVo> queryPageList(PrevOperationEffectBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PrevOperationEffect> lqw = buildQueryWrapper(bo);
        Page<PrevOperationEffectVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        result.getRecords().forEach(this::fillExtraFields);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的双重预防机制运行效果得分列表
     *
     * @param bo 查询条件
     * @return 双重预防机制运行效果得分列表
     */
    @Override
    public List<PrevOperationEffectVo> queryList(PrevOperationEffectBo bo) {
        LambdaQueryWrapper<PrevOperationEffect> lqw = buildQueryWrapper(bo);
        List<PrevOperationEffectVo> list = baseMapper.selectVoList(lqw);
        list.forEach(this::fillExtraFields);
        return list;
    }

    private void fillExtraFields(PrevOperationEffectVo vo) {
        if (vo == null || StringUtils.isBlank(vo.getTenantId())) {
            return;
        }
        String sql = "select company_name from sys_tenant where tenant_id = ?";
        List<String> names = jdbcTemplate.queryForList(sql, String.class, vo.getTenantId());
        if (names != null && !names.isEmpty()) {
            vo.setCompanyName(names.get(0));
        }
    }

    private LambdaQueryWrapper<PrevOperationEffect> buildQueryWrapper(PrevOperationEffectBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PrevOperationEffect> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PrevOperationEffect::getId);
        lqw.eq(bo.getScoreA() != null, PrevOperationEffect::getScoreA, bo.getScoreA());
        lqw.eq(bo.getScoreB() != null, PrevOperationEffect::getScoreB, bo.getScoreB());
        lqw.eq(bo.getAlpha() != null, PrevOperationEffect::getAlpha, bo.getAlpha());
        lqw.eq(bo.getScoreE() != null, PrevOperationEffect::getScoreE, bo.getScoreE());
        lqw.eq(StringUtils.isNotBlank(bo.getEvaluateLevel()), PrevOperationEffect::getEvaluateLevel, bo.getEvaluateLevel());
        lqw.eq(bo.getRiskAnalysisRate() != null, PrevOperationEffect::getRiskAnalysisRate, bo.getRiskAnalysisRate());
        lqw.eq(bo.getTaskCompletionRate() != null, PrevOperationEffect::getTaskCompletionRate, bo.getTaskCompletionRate());
        lqw.eq(bo.getDangerRectificationRate() != null, PrevOperationEffect::getDangerRectificationRate, bo.getDangerRectificationRate());
        lqw.eq(bo.getDutyPersonCompletionRate() != null, PrevOperationEffect::getDutyPersonCompletionRate, bo.getDutyPersonCompletionRate());
        lqw.eq(bo.getDutyMainRate() != null, PrevOperationEffect::getDutyMainRate, bo.getDutyMainRate());
        lqw.eq(bo.getDutyTechRate() != null, PrevOperationEffect::getDutyTechRate, bo.getDutyTechRate());
        lqw.eq(bo.getDutyOpRate() != null, PrevOperationEffect::getDutyOpRate, bo.getDutyOpRate());
        lqw.eq(StringUtils.isNotBlank(bo.getDutyPersonDetails()), PrevOperationEffect::getDutyPersonDetails, bo.getDutyPersonDetails());
        lqw.eq(StringUtils.isNotBlank(bo.getDeductionAnalysisA()), PrevOperationEffect::getDeductionAnalysisA, bo.getDeductionAnalysisA());
        lqw.eq(StringUtils.isNotBlank(bo.getRectificationMeasuresA()), PrevOperationEffect::getRectificationMeasuresA, bo.getRectificationMeasuresA());
        lqw.eq(StringUtils.isNotBlank(bo.getDeductionAnalysisB()), PrevOperationEffect::getDeductionAnalysisB, bo.getDeductionAnalysisB());
        lqw.eq(StringUtils.isNotBlank(bo.getRectificationMeasuresB()), PrevOperationEffect::getRectificationMeasuresB, bo.getRectificationMeasuresB());
        lqw.eq(StringUtils.isNotBlank(bo.getVetoReason()), PrevOperationEffect::getVetoReason, bo.getVetoReason());
        lqw.eq(bo.getStatStartTime() != null, PrevOperationEffect::getStatStartTime, bo.getStatStartTime());
        lqw.eq(bo.getStatEndTime() != null, PrevOperationEffect::getStatEndTime, bo.getStatEndTime());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), PrevOperationEffect::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增双重预防机制运行效果得分
     *
     * @param bo 双重预防机制运行效果得分
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PrevOperationEffectBo bo) {
        PrevOperationEffect add = MapstructUtils.convert(bo, PrevOperationEffect.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改双重预防机制运行效果得分
     *
     * @param bo 双重预防机制运行效果得分
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PrevOperationEffectBo bo) {
        PrevOperationEffect update = MapstructUtils.convert(bo, PrevOperationEffect.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PrevOperationEffect entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除双重预防机制运行效果得分信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteByIds(ids) > 0;
    }
}
