package org.dromara.service.impl;

import org.dromara.common.core.service.DeptService;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.dromara.domain.bo.ThirdUnitsBo;
import org.dromara.domain.vo.ThirdUnitsVo;
import org.dromara.domain.ThirdUnits;
import org.dromara.mapper.ThirdUnitsMapper;
import org.dromara.service.IThirdUnitsService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 第三方单位Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class ThirdUnitsServiceImpl implements IThirdUnitsService {

    private final ThirdUnitsMapper baseMapper;
    private final DeptService deptService;

    /**
     * 查询第三方单位
     *
     * @param id 主键
     * @return 第三方单位
     */
    @Override
    public ThirdUnitsVo queryById(Long id){
        ThirdUnitsVo thirdUnitsVo = baseMapper.selectVoById(id);
        fillExtraFields(thirdUnitsVo);
        return thirdUnitsVo;
    }

    /**
     * 分页查询第三方单位列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 第三方单位分页列表
     */
    @Override
    public TableDataInfo<ThirdUnitsVo> queryPageList(ThirdUnitsBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ThirdUnits> lqw = buildQueryWrapper(bo);
        Page<ThirdUnitsVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        result.getRecords().forEach(this::fillExtraFields);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的第三方单位列表
     *
     * @param bo 查询条件
     * @return 第三方单位列表
     */
    @Override
    public List<ThirdUnitsVo> queryList(ThirdUnitsBo bo) {
        LambdaQueryWrapper<ThirdUnits> lqw = buildQueryWrapper(bo);
        List<ThirdUnitsVo> list = baseMapper.selectVoList(lqw);
        list.forEach(this::fillExtraFields);
        return list;
    }

    /**
     * 填充额外字段
     */
    private void fillExtraFields(ThirdUnitsVo vo) {
        if (vo == null) {
            return;
        }
        if (vo.getDeptId() != null) {
            String s = deptService.selectDeptNameByIds(vo.getDeptId().toString());
            vo.setDeptName(s);
        }
    }

    private LambdaQueryWrapper<ThirdUnits> buildQueryWrapper(ThirdUnitsBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ThirdUnits> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(ThirdUnits::getId);
        lqw.eq(StringUtils.isNotBlank(bo.getUnitCode()), ThirdUnits::getUnitCode, bo.getUnitCode());
        lqw.like(StringUtils.isNotBlank(bo.getUnitName()), ThirdUnits::getUnitName, bo.getUnitName());
        lqw.eq(StringUtils.isNotBlank(bo.getReportUnitCreditIdentifier()), ThirdUnits::getReportUnitCreditIdentifier, bo.getReportUnitCreditIdentifier());
        lqw.eq(bo.getUnitType() != null, ThirdUnits::getUnitType, bo.getUnitType());
        lqw.eq(StringUtils.isNotBlank(bo.getThirdPartyUnitLeader()), ThirdUnits::getThirdPartyUnitLeader, bo.getThirdPartyUnitLeader());
        lqw.eq(StringUtils.isNotBlank(bo.getThirdPartyUnitLeaderTel()), ThirdUnits::getThirdPartyUnitLeaderTel, bo.getThirdPartyUnitLeaderTel());
        lqw.eq(StringUtils.isNotBlank(bo.getUnitAddress()), ThirdUnits::getUnitAddress, bo.getUnitAddress());
        lqw.eq(bo.getUnitStatus() != null, ThirdUnits::getUnitStatus, bo.getUnitStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getAdministrativeDivisionCode()), ThirdUnits::getAdministrativeDivisionCode, bo.getAdministrativeDivisionCode());
        lqw.eq(StringUtils.isNotBlank(bo.getBlacklistReason()), ThirdUnits::getBlacklistReason, bo.getBlacklistReason());
        lqw.eq(bo.getStartingServicePeriod() != null, ThirdUnits::getStartingServicePeriod, bo.getStartingServicePeriod());
        lqw.eq(bo.getServicePeriodLimit() != null, ThirdUnits::getServicePeriodLimit, bo.getServicePeriodLimit());
        lqw.eq(StringUtils.isNotBlank(bo.getLegalPerson()), ThirdUnits::getLegalPerson, bo.getLegalPerson());
        lqw.eq(bo.getDeptId() != null, ThirdUnits::getDeptId, bo.getDeptId());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), ThirdUnits::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增第三方单位
     *
     * @param bo 第三方单位
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(ThirdUnitsBo bo) {
        ThirdUnits add = MapstructUtils.convert(bo, ThirdUnits.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改第三方单位
     *
     * @param bo 第三方单位
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(ThirdUnitsBo bo) {
        ThirdUnits update = MapstructUtils.convert(bo, ThirdUnits.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ThirdUnits entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除第三方单位信息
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
