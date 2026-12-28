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
import org.dromara.domain.vo.ThirdUnitsVo;
import org.springframework.stereotype.Service;
import org.dromara.domain.bo.ThirdUnitsPersonBo;
import org.dromara.domain.vo.ThirdUnitsPersonVo;
import org.dromara.domain.ThirdUnitsPerson;
import org.dromara.mapper.ThirdUnitsPersonMapper;
import org.dromara.service.IThirdUnitsPersonService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 第三方单位人员Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class ThirdUnitsPersonServiceImpl implements IThirdUnitsPersonService {

    private final ThirdUnitsPersonMapper baseMapper;
    private final ThirdUnitsServiceImpl thirdUnitsService;
    /**
     * 查询第三方单位人员
     *
     * @param id 主键
     * @return 第三方单位人员
     */
    @Override
    public ThirdUnitsPersonVo queryById(Long id){
        ThirdUnitsPersonVo thirdUnitsPersonVo = baseMapper.selectVoById(id);
        fillExtraFields(thirdUnitsPersonVo);
        return thirdUnitsPersonVo;
    }

    /**
     * 分页查询第三方单位人员列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 第三方单位人员分页列表
     */
    @Override
    public TableDataInfo<ThirdUnitsPersonVo> queryPageList(ThirdUnitsPersonBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ThirdUnitsPerson> lqw = buildQueryWrapper(bo);
        Page<ThirdUnitsPersonVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        result.getRecords().forEach(this::fillExtraFields);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的第三方单位人员列表
     *
     * @param bo 查询条件
     * @return 第三方单位人员列表
     */
    @Override
    public List<ThirdUnitsPersonVo> queryList(ThirdUnitsPersonBo bo) {
        LambdaQueryWrapper<ThirdUnitsPerson> lqw = buildQueryWrapper(bo);
        List<ThirdUnitsPersonVo> list = baseMapper.selectVoList(lqw);
        list.forEach(this::fillExtraFields);
        return list;
    }

    /**
     * 填充额外字段
     */
    private void fillExtraFields(ThirdUnitsPersonVo vo) {
        if (vo == null) {
            return;
        }
        if (vo.getThirdUnitsId() != null) {
            ThirdUnitsVo thirdUnitsVo = thirdUnitsService.queryById(vo.getThirdUnitsId());
            if (thirdUnitsVo != null) {
                vo.setThirdUnitsName(thirdUnitsVo.getUnitName());
            }
        }
    }

    private LambdaQueryWrapper<ThirdUnitsPerson> buildQueryWrapper(ThirdUnitsPersonBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ThirdUnitsPerson> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(ThirdUnitsPerson::getId);
        lqw.eq(bo.getThirdUnitsId() != null, ThirdUnitsPerson::getThirdUnitsId, bo.getThirdUnitsId());
        lqw.like(StringUtils.isNotBlank(bo.getPersonName()), ThirdUnitsPerson::getPersonName, bo.getPersonName());
        lqw.eq(StringUtils.isNotBlank(bo.getPersonCode()), ThirdUnitsPerson::getPersonCode, bo.getPersonCode());
        lqw.eq(StringUtils.isNotBlank(bo.getIdCode()), ThirdUnitsPerson::getIdCode, bo.getIdCode());
        lqw.eq(bo.getAges() != null, ThirdUnitsPerson::getAges, bo.getAges());
        lqw.eq(bo.getGender() != null, ThirdUnitsPerson::getGender, bo.getGender());
        lqw.eq(StringUtils.isNotBlank(bo.getReason()), ThirdUnitsPerson::getReason, bo.getReason());
        lqw.eq(bo.getStatus() != null, ThirdUnitsPerson::getStatus, bo.getStatus());
        lqw.eq(bo.getEducation() != null, ThirdUnitsPerson::getEducation, bo.getEducation());
        lqw.eq(StringUtils.isNotBlank(bo.getNativePlace()), ThirdUnitsPerson::getNativePlace, bo.getNativePlace());
        lqw.eq(StringUtils.isNotBlank(bo.getNation()), ThirdUnitsPerson::getNation, bo.getNation());
        lqw.eq(StringUtils.isNotBlank(bo.getReasonForBlacklist()), ThirdUnitsPerson::getReasonForBlacklist, bo.getReasonForBlacklist());
        lqw.eq(StringUtils.isNotBlank(bo.getMobilePhone()), ThirdUnitsPerson::getMobilePhone, bo.getMobilePhone());
        lqw.eq(StringUtils.isNotBlank(bo.getJobPosition()), ThirdUnitsPerson::getJobPosition, bo.getJobPosition());
        lqw.eq(bo.getWhetherRisk() != null, ThirdUnitsPerson::getWhetherRisk, bo.getWhetherRisk());
        lqw.eq(bo.getIsSecurityBuilderPeople() != null, ThirdUnitsPerson::getIsSecurityBuilderPeople, bo.getIsSecurityBuilderPeople());
        lqw.eq(bo.getIsRegisterSecurityPeople() != null, ThirdUnitsPerson::getIsRegisterSecurityPeople, bo.getIsRegisterSecurityPeople());
        lqw.eq(bo.getIsSafetyProduceManagePeople() != null, ThirdUnitsPerson::getIsSafetyProduceManagePeople, bo.getIsSafetyProduceManagePeople());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), ThirdUnitsPerson::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增第三方单位人员
     *
     * @param bo 第三方单位人员
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(ThirdUnitsPersonBo bo) {
        ThirdUnitsPerson add = MapstructUtils.convert(bo, ThirdUnitsPerson.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改第三方单位人员
     *
     * @param bo 第三方单位人员
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(ThirdUnitsPersonBo bo) {
        ThirdUnitsPerson update = MapstructUtils.convert(bo, ThirdUnitsPerson.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ThirdUnitsPerson entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除第三方单位人员信息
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
