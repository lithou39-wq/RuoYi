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
import org.dromara.domain.vo.ThirdUnitsVo;
import org.springframework.stereotype.Service;
import org.dromara.domain.bo.ThirdUnitsQualificationBo;
import org.dromara.domain.vo.ThirdUnitsQualificationVo;
import org.dromara.domain.ThirdUnitsQualification;
import org.dromara.mapper.ThirdUnitsQualificationMapper;
import org.dromara.service.IThirdUnitsQualificationService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 第三方单位资质Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class ThirdUnitsQualificationServiceImpl implements IThirdUnitsQualificationService {

    private final ThirdUnitsQualificationMapper baseMapper;
    private final ThirdUnitsServiceImpl thirdUnitsService;
    /**
     * 查询第三方单位资质
     *
     * @param id 主键
     * @return 第三方单位资质
     */
    @Override
    public ThirdUnitsQualificationVo queryById(Long id){
        ThirdUnitsQualificationVo thirdUnitsQualificationVo = baseMapper.selectVoById(id);
        fillExtraFields(thirdUnitsQualificationVo);
        return thirdUnitsQualificationVo;
    }

    /**
     * 分页查询第三方单位资质列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 第三方单位资质分页列表
     */
    @Override
    public TableDataInfo<ThirdUnitsQualificationVo> queryPageList(ThirdUnitsQualificationBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ThirdUnitsQualification> lqw = buildQueryWrapper(bo);
        Page<ThirdUnitsQualificationVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        result.getRecords().forEach(this::fillExtraFields);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的第三方单位资质列表
     *
     * @param bo 查询条件
     * @return 第三方单位资质列表
     */
    @Override
    public List<ThirdUnitsQualificationVo> queryList(ThirdUnitsQualificationBo bo) {
        LambdaQueryWrapper<ThirdUnitsQualification> lqw = buildQueryWrapper(bo);
        List<ThirdUnitsQualificationVo> list = baseMapper.selectVoList(lqw);
        list.forEach(this::fillExtraFields);
        return list;
    }

    /**
     * 填充额外字段
     */
    private void fillExtraFields(ThirdUnitsQualificationVo vo) {
        if (vo == null) {
            return;
        }
        if (vo.getThirdUnitId() != null) {
            ThirdUnitsVo thirdUnitsVo = thirdUnitsService.queryById(vo.getThirdUnitId());
            if (thirdUnitsVo != null) {
                vo.setThirdUnitName(thirdUnitsVo.getUnitName());
            }
        }
    }

    private LambdaQueryWrapper<ThirdUnitsQualification> buildQueryWrapper(ThirdUnitsQualificationBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ThirdUnitsQualification> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(ThirdUnitsQualification::getId);
        lqw.eq(bo.getThirdUnitId() != null, ThirdUnitsQualification::getThirdUnitId, bo.getThirdUnitId());
        lqw.like(StringUtils.isNotBlank(bo.getCertificateName()), ThirdUnitsQualification::getCertificateName, bo.getCertificateName());
        lqw.eq(StringUtils.isNotBlank(bo.getCertificateNo()), ThirdUnitsQualification::getCertificateNo, bo.getCertificateNo());
        lqw.eq(StringUtils.isNotBlank(bo.getQualificationGrade()), ThirdUnitsQualification::getQualificationGrade, bo.getQualificationGrade());
        lqw.eq(bo.getStartingFromValidity() != null, ThirdUnitsQualification::getStartingFromValidity, bo.getStartingFromValidity());
        lqw.eq(bo.getExpiryDate() != null, ThirdUnitsQualification::getExpiryDate, bo.getExpiryDate());
        lqw.eq(StringUtils.isNotBlank(bo.getCertificateFile()), ThirdUnitsQualification::getCertificateFile, bo.getCertificateFile());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), ThirdUnitsQualification::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增第三方单位资质
     *
     * @param bo 第三方单位资质
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(ThirdUnitsQualificationBo bo) {
        ThirdUnitsQualification add = MapstructUtils.convert(bo, ThirdUnitsQualification.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改第三方单位资质
     *
     * @param bo 第三方单位资质
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(ThirdUnitsQualificationBo bo) {
        ThirdUnitsQualification update = MapstructUtils.convert(bo, ThirdUnitsQualification.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ThirdUnitsQualification entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除第三方单位资质信息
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
