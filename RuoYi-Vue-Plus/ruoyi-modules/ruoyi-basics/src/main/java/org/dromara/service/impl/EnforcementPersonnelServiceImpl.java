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
import org.springframework.stereotype.Service;
import org.dromara.domain.bo.EnforcementPersonnelBo;
import org.dromara.domain.vo.EnforcementPersonnelVo;
import org.dromara.domain.EnforcementPersonnel;
import org.dromara.mapper.EnforcementPersonnelMapper;
import org.dromara.service.IEnforcementPersonnelService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 执法人员Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class EnforcementPersonnelServiceImpl implements IEnforcementPersonnelService {

    private final EnforcementPersonnelMapper baseMapper;

    /**
     * 查询执法人员
     *
     * @param id 主键
     * @return 执法人员
     */
    @Override
    public EnforcementPersonnelVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询执法人员列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 执法人员分页列表
     */
    @Override
    public TableDataInfo<EnforcementPersonnelVo> queryPageList(EnforcementPersonnelBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EnforcementPersonnel> lqw = buildQueryWrapper(bo);
        Page<EnforcementPersonnelVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的执法人员列表
     *
     * @param bo 查询条件
     * @return 执法人员列表
     */
    @Override
    public List<EnforcementPersonnelVo> queryList(EnforcementPersonnelBo bo) {
        LambdaQueryWrapper<EnforcementPersonnel> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<EnforcementPersonnel> buildQueryWrapper(EnforcementPersonnelBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EnforcementPersonnel> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(EnforcementPersonnel::getId);
        lqw.like(StringUtils.isNotBlank(bo.getPersonnelName()), EnforcementPersonnel::getPersonnelName, bo.getPersonnelName());
        lqw.eq(bo.getGender() != null, EnforcementPersonnel::getGender, bo.getGender());
        lqw.eq(bo.getEnforcementYears() != null, EnforcementPersonnel::getEnforcementYears, bo.getEnforcementYears());
        lqw.eq(StringUtils.isNotBlank(bo.getAffiliatedUnit()), EnforcementPersonnel::getAffiliatedUnit, bo.getAffiliatedUnit());
        lqw.eq(StringUtils.isNotBlank(bo.getSuperiorAuthority()), EnforcementPersonnel::getSuperiorAuthority, bo.getSuperiorAuthority());
        lqw.eq(StringUtils.isNotBlank(bo.getEnforcementInspectionDept()), EnforcementPersonnel::getEnforcementInspectionDept, bo.getEnforcementInspectionDept());
        lqw.eq(StringUtils.isNotBlank(bo.getOfficePhone()), EnforcementPersonnel::getOfficePhone, bo.getOfficePhone());
        lqw.eq(StringUtils.isNotBlank(bo.getContactInfo()), EnforcementPersonnel::getContactInfo, bo.getContactInfo());
        lqw.like(StringUtils.isNotBlank(bo.getJurisdictionCaseName()), EnforcementPersonnel::getJurisdictionCaseName, bo.getJurisdictionCaseName());
        lqw.eq(StringUtils.isNotBlank(bo.getAttachment()), EnforcementPersonnel::getAttachment, bo.getAttachment());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), EnforcementPersonnel::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增执法人员
     *
     * @param bo 执法人员
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EnforcementPersonnelBo bo) {
        EnforcementPersonnel add = MapstructUtils.convert(bo, EnforcementPersonnel.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改执法人员
     *
     * @param bo 执法人员
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EnforcementPersonnelBo bo) {
        EnforcementPersonnel update = MapstructUtils.convert(bo, EnforcementPersonnel.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EnforcementPersonnel entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除执法人员信息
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
