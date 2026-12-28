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
import org.dromara.domain.bo.EmeEmeMedicalOrgBo;
import org.dromara.domain.vo.EmeEmeMedicalOrgVo;
import org.dromara.domain.EmeEmeMedicalOrg;
import org.dromara.mapper.EmeEmeMedicalOrgMapper;
import org.dromara.service.IEmeEmeMedicalOrgService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 医疗机构资源Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class EmeEmeMedicalOrgServiceImpl implements IEmeEmeMedicalOrgService {

    private final EmeEmeMedicalOrgMapper baseMapper;

    /**
     * 查询医疗机构资源
     *
     * @param id 主键
     * @return 医疗机构资源
     */
    @Override
    public EmeEmeMedicalOrgVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询医疗机构资源列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 医疗机构资源分页列表
     */
    @Override
    public TableDataInfo<EmeEmeMedicalOrgVo> queryPageList(EmeEmeMedicalOrgBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EmeEmeMedicalOrg> lqw = buildQueryWrapper(bo);
        Page<EmeEmeMedicalOrgVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的医疗机构资源列表
     *
     * @param bo 查询条件
     * @return 医疗机构资源列表
     */
    @Override
    public List<EmeEmeMedicalOrgVo> queryList(EmeEmeMedicalOrgBo bo) {
        LambdaQueryWrapper<EmeEmeMedicalOrg> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<EmeEmeMedicalOrg> buildQueryWrapper(EmeEmeMedicalOrgBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EmeEmeMedicalOrg> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(EmeEmeMedicalOrg::getId);
        lqw.like(StringUtils.isNotBlank(bo.getHospitalName()), EmeEmeMedicalOrg::getHospitalName, bo.getHospitalName());
        lqw.eq(StringUtils.isNotBlank(bo.getAreaCode()), EmeEmeMedicalOrg::getAreaCode, bo.getAreaCode());
        lqw.eq(bo.getHospitalType() != null, EmeEmeMedicalOrg::getHospitalType, bo.getHospitalType());
        lqw.eq(bo.getInstitutionLevel() != null, EmeEmeMedicalOrg::getInstitutionLevel, bo.getInstitutionLevel());
        lqw.eq(StringUtils.isNotBlank(bo.getLeader()), EmeEmeMedicalOrg::getLeader, bo.getLeader());
        lqw.eq(StringUtils.isNotBlank(bo.getLeaderTel()), EmeEmeMedicalOrg::getLeaderTel, bo.getLeaderTel());
        lqw.eq(StringUtils.isNotBlank(bo.getLandline()), EmeEmeMedicalOrg::getLandline, bo.getLandline());
        lqw.eq(bo.getBedsNum() != null, EmeEmeMedicalOrg::getBedsNum, bo.getBedsNum());
        lqw.eq(bo.getAmbulancesNum() != null, EmeEmeMedicalOrg::getAmbulancesNum, bo.getAmbulancesNum());
        lqw.eq(StringUtils.isNotBlank(bo.getIntroduction()), EmeEmeMedicalOrg::getIntroduction, bo.getIntroduction());
        lqw.eq(StringUtils.isNotBlank(bo.getAddress()), EmeEmeMedicalOrg::getAddress, bo.getAddress());
        lqw.eq(StringUtils.isNotBlank(bo.getGeo()), EmeEmeMedicalOrg::getGeo, bo.getGeo());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), EmeEmeMedicalOrg::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增医疗机构资源
     *
     * @param bo 医疗机构资源
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EmeEmeMedicalOrgBo bo) {
        EmeEmeMedicalOrg add = MapstructUtils.convert(bo, EmeEmeMedicalOrg.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改医疗机构资源
     *
     * @param bo 医疗机构资源
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EmeEmeMedicalOrgBo bo) {
        EmeEmeMedicalOrg update = MapstructUtils.convert(bo, EmeEmeMedicalOrg.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EmeEmeMedicalOrg entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除医疗机构资源信息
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
