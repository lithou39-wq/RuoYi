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
import org.dromara.domain.bo.BaseCompanyCertificateBo;
import org.dromara.domain.vo.BaseCompanyCertificateVo;
import org.dromara.domain.BaseCompanyCertificate;
import org.dromara.mapper.BaseCompanyCertificateMapper;
import org.dromara.service.IBaseCompanyCertificateService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 企业资质信息Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-12
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class BaseCompanyCertificateServiceImpl implements IBaseCompanyCertificateService {

    private final BaseCompanyCertificateMapper baseMapper;

    /**
     * 查询企业资质信息
     *
     * @param id 主键
     * @return 企业资质信息
     */
    @Override
    public BaseCompanyCertificateVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询企业资质信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 企业资质信息分页列表
     */
    @Override
    public TableDataInfo<BaseCompanyCertificateVo> queryPageList(BaseCompanyCertificateBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<BaseCompanyCertificate> lqw = buildQueryWrapper(bo);
        Page<BaseCompanyCertificateVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的企业资质信息列表
     *
     * @param bo 查询条件
     * @return 企业资质信息列表
     */
    @Override
    public List<BaseCompanyCertificateVo> queryList(BaseCompanyCertificateBo bo) {
        LambdaQueryWrapper<BaseCompanyCertificate> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<BaseCompanyCertificate> buildQueryWrapper(BaseCompanyCertificateBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<BaseCompanyCertificate> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(BaseCompanyCertificate::getId);
        lqw.eq(bo.getCertType() != null, BaseCompanyCertificate::getCertType, bo.getCertType());
        lqw.like(StringUtils.isNotBlank(bo.getCertName()), BaseCompanyCertificate::getCertName, bo.getCertName());
        lqw.eq(StringUtils.isNotBlank(bo.getCertCode()), BaseCompanyCertificate::getCertCode, bo.getCertCode());
        lqw.eq(StringUtils.isNotBlank(bo.getCertLevel()), BaseCompanyCertificate::getCertLevel, bo.getCertLevel());
        lqw.eq(StringUtils.isNotBlank(bo.getIssuingAuthority()), BaseCompanyCertificate::getIssuingAuthority, bo.getIssuingAuthority());
        lqw.eq(bo.getSendTime() != null, BaseCompanyCertificate::getSendTime, bo.getSendTime());
        lqw.eq(bo.getOverTime() != null, BaseCompanyCertificate::getOverTime, bo.getOverTime());
        lqw.eq(bo.getIsValid() != null, BaseCompanyCertificate::getIsValid, bo.getIsValid());
        lqw.eq(bo.getNextChecktime() != null, BaseCompanyCertificate::getNextChecktime, bo.getNextChecktime());
        lqw.eq(bo.getSsoId() != null, BaseCompanyCertificate::getSsoId, bo.getSsoId());
        lqw.eq(bo.getDeptId() != null, BaseCompanyCertificate::getDeptId, bo.getDeptId());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), BaseCompanyCertificate::getTenantId, bo.getTenantId());
        
        if (bo.getExpireType() != null) {
            java.time.LocalDateTime now = java.time.LocalDateTime.now();
            if (bo.getExpireType() == 1) {
                lqw.lt(BaseCompanyCertificate::getOverTime, now);
            } else if (bo.getExpireType() == 2) {
                lqw.between(BaseCompanyCertificate::getOverTime, now, now.plusDays(7));
            } else if (bo.getExpireType() == 3) {
                lqw.between(BaseCompanyCertificate::getOverTime, now, now.plusMonths(1));
            }
        }
        
        return lqw;
    }

    /**
     * 新增企业资质信息
     *
     * @param bo 企业资质信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(BaseCompanyCertificateBo bo) {
        BaseCompanyCertificate add = MapstructUtils.convert(bo, BaseCompanyCertificate.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改企业资质信息
     *
     * @param bo 企业资质信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(BaseCompanyCertificateBo bo) {
        BaseCompanyCertificate update = MapstructUtils.convert(bo, BaseCompanyCertificate.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(BaseCompanyCertificate entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除企业资质信息信息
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
