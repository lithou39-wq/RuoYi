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
import org.dromara.domain.bo.ThirdUnitsPersonQualificationBo;
import org.dromara.domain.vo.ThirdUnitsPersonQualificationVo;
import org.dromara.domain.ThirdUnitsPersonQualification;
import org.dromara.mapper.ThirdUnitsPersonQualificationMapper;
import org.dromara.service.IThirdUnitsPersonQualificationService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 第三方人员资质Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class ThirdUnitsPersonQualificationServiceImpl implements IThirdUnitsPersonQualificationService {

    private final ThirdUnitsPersonQualificationMapper baseMapper;
    private final ThirdUnitsPersonServiceImpl thirdUnitsPersonServiceImpl;
    /**
     * 查询第三方人员资质
     *
     * @param id 主键
     * @return 第三方人员资质
     */
    @Override
    public ThirdUnitsPersonQualificationVo queryById(Long id){
        ThirdUnitsPersonQualificationVo thirdUnitsPersonQualificationVo = baseMapper.selectVoById(id);
        fillExtraFields(thirdUnitsPersonQualificationVo);
        return thirdUnitsPersonQualificationVo;
    }

    /**
     * 分页查询第三方人员资质列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 第三方人员资质分页列表
     */
    @Override
    public TableDataInfo<ThirdUnitsPersonQualificationVo> queryPageList(ThirdUnitsPersonQualificationBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ThirdUnitsPersonQualification> lqw = buildQueryWrapper(bo);
        Page<ThirdUnitsPersonQualificationVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        result.getRecords().forEach(this::fillExtraFields);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的第三方人员资质列表
     *
     * @param bo 查询条件
     * @return 第三方人员资质列表
     */
    @Override
    public List<ThirdUnitsPersonQualificationVo> queryList(ThirdUnitsPersonQualificationBo bo) {
        LambdaQueryWrapper<ThirdUnitsPersonQualification> lqw = buildQueryWrapper(bo);
        List<ThirdUnitsPersonQualificationVo> list = baseMapper.selectVoList(lqw);
        list.forEach(this::fillExtraFields);
        return list;
    }

    /**
     * 填充额外字段
     */
    private void fillExtraFields(ThirdUnitsPersonQualificationVo vo) {
        if (vo == null) {
            return;
        }
        if (vo.getThirdUnitsPersonId() != null) {
            ThirdUnitsPersonVo thirdUnitsPersonVo = thirdUnitsPersonServiceImpl.queryById(vo.getThirdUnitsPersonId());
            if (thirdUnitsPersonVo != null) {
                vo.setThirdUnitsPersonName(thirdUnitsPersonVo.getPersonName());
            }
        }
    }

    private LambdaQueryWrapper<ThirdUnitsPersonQualification> buildQueryWrapper(ThirdUnitsPersonQualificationBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ThirdUnitsPersonQualification> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(ThirdUnitsPersonQualification::getId);
        lqw.eq(bo.getThirdUnitsPersonId() != null, ThirdUnitsPersonQualification::getThirdUnitsPersonId, bo.getThirdUnitsPersonId());
        lqw.eq(bo.getQualificationType() != null, ThirdUnitsPersonQualification::getQualificationType, bo.getQualificationType());
        lqw.like(StringUtils.isNotBlank(bo.getCertificateName()), ThirdUnitsPersonQualification::getCertificateName, bo.getCertificateName());
        lqw.eq(StringUtils.isNotBlank(bo.getCertificateNo()), ThirdUnitsPersonQualification::getCertificateNo, bo.getCertificateNo());
        lqw.eq(StringUtils.isNotBlank(bo.getLicenceIssuingAuthority()), ThirdUnitsPersonQualification::getLicenceIssuingAuthority, bo.getLicenceIssuingAuthority());
        lqw.eq(bo.getInitialCollectionTime() != null, ThirdUnitsPersonQualification::getInitialCollectionTime, bo.getInitialCollectionTime());
        lqw.eq(bo.getNextReviewDate() != null, ThirdUnitsPersonQualification::getNextReviewDate, bo.getNextReviewDate());
        lqw.eq(bo.getFromCertificateValidity() != null, ThirdUnitsPersonQualification::getFromCertificateValidity, bo.getFromCertificateValidity());
        lqw.eq(bo.getEndValidityCertificate() != null, ThirdUnitsPersonQualification::getEndValidityCertificate, bo.getEndValidityCertificate());
        lqw.eq(StringUtils.isNotBlank(bo.getQualificationGrade()), ThirdUnitsPersonQualification::getQualificationGrade, bo.getQualificationGrade());
        lqw.eq(StringUtils.isNotBlank(bo.getCertFile()), ThirdUnitsPersonQualification::getCertFile, bo.getCertFile());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), ThirdUnitsPersonQualification::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增第三方人员资质
     *
     * @param bo 第三方人员资质
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(ThirdUnitsPersonQualificationBo bo) {
        ThirdUnitsPersonQualification add = MapstructUtils.convert(bo, ThirdUnitsPersonQualification.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改第三方人员资质
     *
     * @param bo 第三方人员资质
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(ThirdUnitsPersonQualificationBo bo) {
        ThirdUnitsPersonQualification update = MapstructUtils.convert(bo, ThirdUnitsPersonQualification.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ThirdUnitsPersonQualification entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除第三方人员资质信息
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
