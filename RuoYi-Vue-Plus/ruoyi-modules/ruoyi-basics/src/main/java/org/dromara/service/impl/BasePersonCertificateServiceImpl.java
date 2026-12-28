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
import org.dromara.domain.vo.BaseDangerVo;
import org.dromara.domain.vo.BasePersonRecordVo;
import org.springframework.stereotype.Service;
import org.dromara.domain.bo.BasePersonCertificateBo;
import org.dromara.domain.vo.BasePersonCertificateVo;
import org.dromara.domain.BasePersonCertificate;
import org.dromara.mapper.BasePersonCertificateMapper;
import org.dromara.service.IBasePersonCertificateService;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 人员资质信息Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-13
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class BasePersonCertificateServiceImpl implements IBasePersonCertificateService {

    private final BasePersonCertificateMapper baseMapper;
    private final DeptService deptService;
    private final BasePersonRecordServiceImpl basePersonRecordService;
    /**
     * 查询人员资质信息
     *
     * @param id 主键
     * @return 人员资质信息
     */
    @Override
    public BasePersonCertificateVo queryById(Long id){
        BasePersonCertificateVo basePersonCertificateVo = baseMapper.selectVoById(id);
        fillExtraFields(basePersonCertificateVo);
        return basePersonCertificateVo;
    }

    /**
     * 分页查询人员资质信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 人员资质信息分页列表
     */
    @Override
    public TableDataInfo<BasePersonCertificateVo> queryPageList(BasePersonCertificateBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<BasePersonCertificate> lqw = buildQueryWrapper(bo);
        Page<BasePersonCertificateVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        result.getRecords().forEach(this::fillExtraFields);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的人员资质信息列表
     *
     * @param bo 查询条件
     * @return 人员资质信息列表
     */
    @Override
    public List<BasePersonCertificateVo> queryList(BasePersonCertificateBo bo) {
        LambdaQueryWrapper<BasePersonCertificate> lqw = buildQueryWrapper(bo);
        List<BasePersonCertificateVo> list = baseMapper.selectVoList(lqw);
        list.forEach(this::fillExtraFields);
        return list;
    }

    /**
     * 填充额外字段
     */
    private void fillExtraFields(BasePersonCertificateVo vo) {
        if (vo == null) {
            return;
        }
        if (vo.getDeptId() != null) {
            String s = deptService.selectDeptNameByIds(vo.getDeptId().toString());
            vo.setDeptName(s);
        }
        if (vo.getPersonId() != null) {
            BasePersonRecordVo basePersonRecordVo = basePersonRecordService.queryById(vo.getPersonId());
            if (basePersonRecordVo != null) {
                vo.setPersonName(basePersonRecordVo.getName());
            }
        }
    }

    private LambdaQueryWrapper<BasePersonCertificate> buildQueryWrapper(BasePersonCertificateBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<BasePersonCertificate> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(BasePersonCertificate::getId);
        lqw.eq(bo.getPersonId() != null, BasePersonCertificate::getPersonId, bo.getPersonId());
        lqw.like(StringUtils.isNotBlank(bo.getCertificateName()), BasePersonCertificate::getCertificateName, bo.getCertificateName());
        lqw.eq(StringUtils.isNotBlank(bo.getCertificateCode()), BasePersonCertificate::getCertificateCode, bo.getCertificateCode());
        lqw.eq(StringUtils.isNotBlank(bo.getIssuingAuthority()), BasePersonCertificate::getIssuingAuthority, bo.getIssuingAuthority());
        lqw.eq(bo.getIssuingDate() != null, BasePersonCertificate::getIssuingDate, bo.getIssuingDate());
        lqw.eq(bo.getEffectiveStartDate() != null, BasePersonCertificate::getEffectiveStartDate, bo.getEffectiveStartDate());
        lqw.eq(bo.getEffectiveEndDate() != null, BasePersonCertificate::getEffectiveEndDate, bo.getEffectiveEndDate());
        lqw.eq(bo.getReviewExpirationDate() != null, BasePersonCertificate::getReviewExpirationDate, bo.getReviewExpirationDate());
        lqw.eq(StringUtils.isNotBlank(bo.getAttachments()), BasePersonCertificate::getAttachments, bo.getAttachments());
        lqw.eq(bo.getCertificateType() != null, BasePersonCertificate::getCertificateType, bo.getCertificateType());
        lqw.eq(bo.getDeptId() != null, BasePersonCertificate::getDeptId, bo.getDeptId());
        if (bo.getExpireStatus() != null) {
            if (bo.getExpireStatus() == 1) {
                lqw.lt(BasePersonCertificate::getEffectiveEndDate, new Date());
            } else if (bo.getExpireStatus() == 2) {
                lqw.lt(BasePersonCertificate::getReviewExpirationDate, new Date());
            }
        }
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), BasePersonCertificate::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增人员资质信息
     *
     * @param bo 人员资质信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(BasePersonCertificateBo bo) {
        BasePersonCertificate add = MapstructUtils.convert(bo, BasePersonCertificate.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改人员资质信息
     *
     * @param bo 人员资质信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(BasePersonCertificateBo bo) {
        BasePersonCertificate update = MapstructUtils.convert(bo, BasePersonCertificate.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(BasePersonCertificate entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除人员资质信息信息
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
