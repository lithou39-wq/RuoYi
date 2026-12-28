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
import org.dromara.domain.vo.ThirdUnitsPersonVo;
import org.dromara.domain.vo.ThirdUnitsVo;
import org.springframework.stereotype.Service;
import org.dromara.domain.bo.ThirdUnitsSafetyTrainingBo;
import org.dromara.domain.vo.ThirdUnitsSafetyTrainingVo;
import org.dromara.domain.ThirdUnitsSafetyTraining;
import org.dromara.mapper.ThirdUnitsSafetyTrainingMapper;
import org.dromara.service.IThirdUnitsSafetyTrainingService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 第三方单位安全教育培训记录Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class ThirdUnitsSafetyTrainingServiceImpl implements IThirdUnitsSafetyTrainingService {

    private final ThirdUnitsSafetyTrainingMapper baseMapper;
    private final ThirdUnitsPersonServiceImpl thirdUnitsPersonService;

    /**
     * 查询第三方单位安全教育培训记录
     *
     * @param id 主键
     * @return 第三方单位安全教育培训记录
     */
    @Override
    public ThirdUnitsSafetyTrainingVo queryById(Long id){
        ThirdUnitsSafetyTrainingVo thirdUnitsSafetyTrainingVo = baseMapper.selectVoById(id);
        fillExtraFields(thirdUnitsSafetyTrainingVo);
        return thirdUnitsSafetyTrainingVo;
    }

    /**
     * 分页查询第三方单位安全教育培训记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 第三方单位安全教育培训记录分页列表
     */
    @Override
    public TableDataInfo<ThirdUnitsSafetyTrainingVo> queryPageList(ThirdUnitsSafetyTrainingBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ThirdUnitsSafetyTraining> lqw = buildQueryWrapper(bo);
        Page<ThirdUnitsSafetyTrainingVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        result.getRecords().forEach(this::fillExtraFields);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的第三方单位安全教育培训记录列表
     *
     * @param bo 查询条件
     * @return 第三方单位安全教育培训记录列表
     */
    @Override
    public List<ThirdUnitsSafetyTrainingVo> queryList(ThirdUnitsSafetyTrainingBo bo) {
        LambdaQueryWrapper<ThirdUnitsSafetyTraining> lqw = buildQueryWrapper(bo);
        List<ThirdUnitsSafetyTrainingVo> list = baseMapper.selectVoList(lqw);
        list.forEach(this::fillExtraFields);
        return list;
    }

    /**
     * 填充额外字段
     */
    private void fillExtraFields(ThirdUnitsSafetyTrainingVo vo) {
        if (vo == null) {
            return;
        }
        if (vo.getThirdPersonId() != null) {
            ThirdUnitsPersonVo thirdUnitsPersonVo = thirdUnitsPersonService.queryById(vo.getThirdPersonId());
            if (thirdUnitsPersonVo != null) {
                vo.setThirdPersonName(thirdUnitsPersonVo.getPersonName());
                vo.setThirdUnitName(thirdUnitsPersonVo.getThirdUnitsName());
            }
        }
    }

    private LambdaQueryWrapper<ThirdUnitsSafetyTraining> buildQueryWrapper(ThirdUnitsSafetyTrainingBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ThirdUnitsSafetyTraining> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(ThirdUnitsSafetyTraining::getId);
        lqw.eq(bo.getThirdUnitId() != null, ThirdUnitsSafetyTraining::getThirdUnitId, bo.getThirdUnitId());
        lqw.eq(bo.getThirdPersonId() != null, ThirdUnitsSafetyTraining::getThirdPersonId, bo.getThirdPersonId());
        lqw.eq(bo.getTrainType() != null, ThirdUnitsSafetyTraining::getTrainType, bo.getTrainType());
        lqw.like(StringUtils.isNotBlank(bo.getTrainName()), ThirdUnitsSafetyTraining::getTrainName, bo.getTrainName());
        lqw.eq(StringUtils.isNotBlank(bo.getTrainContent()), ThirdUnitsSafetyTraining::getTrainContent, bo.getTrainContent());
        lqw.eq(bo.getTrainTimed() != null, ThirdUnitsSafetyTraining::getTrainTimed, bo.getTrainTimed());
        lqw.eq(bo.getTrainScore() != null, ThirdUnitsSafetyTraining::getTrainScore, bo.getTrainScore());
        lqw.eq(bo.getWhetherValid() != null, ThirdUnitsSafetyTraining::getWhetherValid, bo.getWhetherValid());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), ThirdUnitsSafetyTraining::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增第三方单位安全教育培训记录
     *
     * @param bo 第三方单位安全教育培训记录
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(ThirdUnitsSafetyTrainingBo bo) {
        ThirdUnitsSafetyTraining add = MapstructUtils.convert(bo, ThirdUnitsSafetyTraining.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改第三方单位安全教育培训记录
     *
     * @param bo 第三方单位安全教育培训记录
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(ThirdUnitsSafetyTrainingBo bo) {
        ThirdUnitsSafetyTraining update = MapstructUtils.convert(bo, ThirdUnitsSafetyTraining.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ThirdUnitsSafetyTraining entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除第三方单位安全教育培训记录信息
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
