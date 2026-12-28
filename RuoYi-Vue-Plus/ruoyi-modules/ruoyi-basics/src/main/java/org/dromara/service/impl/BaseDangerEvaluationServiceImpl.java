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
import org.dromara.domain.vo.BaseDangerVo;
import org.springframework.stereotype.Service;
import org.dromara.domain.bo.BaseDangerEvaluationBo;
import org.dromara.domain.vo.BaseDangerEvaluationVo;
import org.dromara.domain.BaseDangerEvaluation;
import org.dromara.mapper.BaseDangerEvaluationMapper;
import org.dromara.service.IBaseDangerEvaluationService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 重大危险源评价/评估报告Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class BaseDangerEvaluationServiceImpl implements IBaseDangerEvaluationService {

    private final BaseDangerEvaluationMapper baseMapper;
    private final BaseDangerServiceImpl baseDangerService;

    /**
     * 查询重大危险源评价/评估报告
     *
     * @param id 主键
     * @return 重大危险源评价/评估报告
     */
    @Override
    public BaseDangerEvaluationVo queryById(Long id){
        BaseDangerEvaluationVo baseDangerEvaluationVo = baseMapper.selectVoById(id);
        fillExtraFields(baseDangerEvaluationVo);
        return baseDangerEvaluationVo;
    }

    /**
     * 分页查询重大危险源评价/评估报告列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 重大危险源评价/评估报告分页列表
     */
    @Override
    public TableDataInfo<BaseDangerEvaluationVo> queryPageList(BaseDangerEvaluationBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<BaseDangerEvaluation> lqw = buildQueryWrapper(bo);
        Page<BaseDangerEvaluationVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        result.getRecords().forEach(this::fillExtraFields);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的重大危险源评价/评估报告列表
     *
     * @param bo 查询条件
     * @return 重大危险源评价/评估报告列表
     */
    @Override
    public List<BaseDangerEvaluationVo> queryList(BaseDangerEvaluationBo bo) {
        LambdaQueryWrapper<BaseDangerEvaluation> lqw = buildQueryWrapper(bo);
        List<BaseDangerEvaluationVo> list = baseMapper.selectVoList(lqw);
        list.forEach(this::fillExtraFields);
        return list;
    }

    /**
     * 填充额外字段
     */
    private void fillExtraFields(BaseDangerEvaluationVo vo) {
        if (vo == null) {
            return;
        }
        if (vo.getDangerId() != null) {
            BaseDangerVo baseDangerVo = baseDangerService.queryById(vo.getDangerId());
            if (baseDangerVo != null) {
                vo.setHazardName(baseDangerVo.getHazardName());
            }
        }
    }

    private LambdaQueryWrapper<BaseDangerEvaluation> buildQueryWrapper(BaseDangerEvaluationBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<BaseDangerEvaluation> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(BaseDangerEvaluation::getId);
        lqw.like(StringUtils.isNotBlank(bo.getReportName()), BaseDangerEvaluation::getReportName, bo.getReportName());
        lqw.eq(bo.getDangerId() != null, BaseDangerEvaluation::getDangerId, bo.getDangerId());
        lqw.eq(bo.getCertificateType() != null, BaseDangerEvaluation::getCertificateType, bo.getCertificateType());
        lqw.eq(bo.getRegtime() != null, BaseDangerEvaluation::getRegtime, bo.getRegtime());
        lqw.eq(bo.getEndtime() != null, BaseDangerEvaluation::getEndtime, bo.getEndtime());
        lqw.like(StringUtils.isNotBlank(bo.getOrganizationName()), BaseDangerEvaluation::getOrganizationName, bo.getOrganizationName());
        lqw.like(StringUtils.isNotBlank(bo.getAgentName()), BaseDangerEvaluation::getAgentName, bo.getAgentName());
        lqw.eq(StringUtils.isNotBlank(bo.getContactPhone()), BaseDangerEvaluation::getContactPhone, bo.getContactPhone());
        lqw.eq(StringUtils.isNotBlank(bo.getAttachment()), BaseDangerEvaluation::getAttachment, bo.getAttachment());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), BaseDangerEvaluation::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增重大危险源评价/评估报告
     *
     * @param bo 重大危险源评价/评估报告
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(BaseDangerEvaluationBo bo) {
        BaseDangerEvaluation add = MapstructUtils.convert(bo, BaseDangerEvaluation.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改重大危险源评价/评估报告
     *
     * @param bo 重大危险源评价/评估报告
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(BaseDangerEvaluationBo bo) {
        BaseDangerEvaluation update = MapstructUtils.convert(bo, BaseDangerEvaluation.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(BaseDangerEvaluation entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除重大危险源评价/评估报告信息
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
