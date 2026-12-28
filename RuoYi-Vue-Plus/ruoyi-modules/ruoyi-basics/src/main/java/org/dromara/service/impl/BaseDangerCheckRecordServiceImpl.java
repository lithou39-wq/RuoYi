package org.dromara.service.impl;

import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.domain.vo.BaseDangerEvaluationVo;
import org.dromara.domain.vo.BaseDangerVo;
import org.dromara.domain.vo.PrevDangerInvestigationVo;
import org.springframework.stereotype.Service;
import org.dromara.domain.bo.BaseDangerCheckRecordBo;
import org.dromara.domain.vo.BaseDangerCheckRecordVo;
import org.dromara.domain.BaseDangerCheckRecord;
import org.dromara.mapper.BaseDangerCheckRecordMapper;
import org.dromara.service.IBaseDangerCheckRecordService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 重大危险源抽查记录Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-21
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class BaseDangerCheckRecordServiceImpl implements IBaseDangerCheckRecordService {

    private final BaseDangerCheckRecordMapper baseMapper;
    private final PrevDangerInvestigationServiceImpl prevDangerInvestigationService;

    /**
     * 查询重大危险源抽查记录
     *
     * @param id 主键
     * @return 重大危险源抽查记录
     */
    @Override
    public BaseDangerCheckRecordVo queryById(Long id){
        BaseDangerCheckRecordVo baseDangerCheckRecordVo = baseMapper.selectVoById(id);
        fillExtraFields(baseDangerCheckRecordVo);
        return baseDangerCheckRecordVo;
    }

    /**
     * 分页查询重大危险源抽查记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 重大危险源抽查记录分页列表
     */
    @Override
    public TableDataInfo<BaseDangerCheckRecordVo> queryPageList(BaseDangerCheckRecordBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<BaseDangerCheckRecord> lqw = buildQueryWrapper(bo);
        Page<BaseDangerCheckRecordVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        result.getRecords().forEach(this::fillExtraFields);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的重大危险源抽查记录列表
     *
     * @param bo 查询条件
     * @return 重大危险源抽查记录列表
     */
    @Override
    public List<BaseDangerCheckRecordVo> queryList(BaseDangerCheckRecordBo bo) {
        LambdaQueryWrapper<BaseDangerCheckRecord> lqw = buildQueryWrapper(bo);
        List<BaseDangerCheckRecordVo> list = baseMapper.selectVoList(lqw);
        list.forEach(this::fillExtraFields);
        return baseMapper.selectVoList(lqw);
    }

    /**
     * 填充额外字段
     */
    private void fillExtraFields(BaseDangerCheckRecordVo vo) {
        if (vo == null) {
            return;
        }
        if (!StringUtils.isEmpty(vo.getDangerInvestigationName())) {
            String[] split = vo.getDangerInvestigationName().split(",");
            StringBuilder stringBuilder = new StringBuilder();
            for (String s : split) {
                PrevDangerInvestigationVo prevDangerInvestigationVo = prevDangerInvestigationService.queryById(Long.valueOf(s));
                stringBuilder.append(prevDangerInvestigationVo.getDangerName()).append(",");
            }
            if(!stringBuilder.isEmpty()){
                vo.setDangerInvestigationName(stringBuilder.substring(0, stringBuilder.length()-1));
            }
        }
    }

    private LambdaQueryWrapper<BaseDangerCheckRecord> buildQueryWrapper(BaseDangerCheckRecordBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<BaseDangerCheckRecord> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(BaseDangerCheckRecord::getId);
        lqw.like(StringUtils.isNotBlank(bo.getEnterpriseName()), BaseDangerCheckRecord::getEnterpriseName, bo.getEnterpriseName());
        lqw.eq(bo.getSpotCheckDate() != null, BaseDangerCheckRecord::getSpotCheckDate, bo.getSpotCheckDate());
        lqw.eq(StringUtils.isNotBlank(bo.getInspector()), BaseDangerCheckRecord::getInspector, bo.getInspector());
        lqw.eq(bo.getHasHazards() != null, BaseDangerCheckRecord::getHasHazards, bo.getHasHazards());
        lqw.eq(StringUtils.isNotBlank(bo.getDangerInvestigationIds()), BaseDangerCheckRecord::getDangerInvestigationIds, bo.getDangerInvestigationIds());
        lqw.eq(bo.getMetricsOnline() != null, BaseDangerCheckRecord::getMetricsOnline, bo.getMetricsOnline());
        lqw.eq(bo.getVideoOnline() != null, BaseDangerCheckRecord::getVideoOnline, bo.getVideoOnline());
        lqw.eq(bo.getDutyPersonnel() != null, BaseDangerCheckRecord::getDutyPersonnel, bo.getDutyPersonnel());
        lqw.eq(bo.getSafetyCommitment() != null, BaseDangerCheckRecord::getSafetyCommitment, bo.getSafetyCommitment());
        lqw.eq(bo.getContractedResponsibility() != null, BaseDangerCheckRecord::getContractedResponsibility, bo.getContractedResponsibility());
        lqw.eq(StringUtils.isNotBlank(bo.getAttachment()), BaseDangerCheckRecord::getAttachment, bo.getAttachment());
        lqw.eq(bo.getDeptId() != null, BaseDangerCheckRecord::getDeptId, bo.getDeptId());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), BaseDangerCheckRecord::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增重大危险源抽查记录
     *
     * @param bo 重大危险源抽查记录
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(BaseDangerCheckRecordBo bo) {
        BaseDangerCheckRecord add = MapstructUtils.convert(bo, BaseDangerCheckRecord.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改重大危险源抽查记录
     *
     * @param bo 重大危险源抽查记录
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(BaseDangerCheckRecordBo bo) {
        BaseDangerCheckRecord update = MapstructUtils.convert(bo, BaseDangerCheckRecord.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(BaseDangerCheckRecord entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除重大危险源抽查记录信息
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
