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
import org.dromara.domain.bo.ThirdUnitsProjectInfoBo;
import org.dromara.domain.vo.ThirdUnitsProjectInfoVo;
import org.dromara.domain.ThirdUnitsProjectInfo;
import org.dromara.mapper.ThirdUnitsProjectInfoMapper;
import org.dromara.service.IThirdUnitsProjectInfoService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 第三方单位项目基本信息Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class ThirdUnitsProjectInfoServiceImpl implements IThirdUnitsProjectInfoService {

    private final ThirdUnitsProjectInfoMapper baseMapper;
    private final ThirdUnitsServiceImpl thirdUnitsService;
    /**
     * 查询第三方单位项目基本信息
     *
     * @param id 主键
     * @return 第三方单位项目基本信息
     */
    @Override
    public ThirdUnitsProjectInfoVo queryById(Long id){
        ThirdUnitsProjectInfoVo thirdUnitsProjectInfoVo = baseMapper.selectVoById(id);
        fillExtraFields(thirdUnitsProjectInfoVo);
        return thirdUnitsProjectInfoVo;
    }

    /**
     * 分页查询第三方单位项目基本信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 第三方单位项目基本信息分页列表
     */
    @Override
    public TableDataInfo<ThirdUnitsProjectInfoVo> queryPageList(ThirdUnitsProjectInfoBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ThirdUnitsProjectInfo> lqw = buildQueryWrapper(bo);
        Page<ThirdUnitsProjectInfoVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        result.getRecords().forEach(this::fillExtraFields);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的第三方单位项目基本信息列表
     *
     * @param bo 查询条件
     * @return 第三方单位项目基本信息列表
     */
    @Override
    public List<ThirdUnitsProjectInfoVo> queryList(ThirdUnitsProjectInfoBo bo) {
        LambdaQueryWrapper<ThirdUnitsProjectInfo> lqw = buildQueryWrapper(bo);
        List<ThirdUnitsProjectInfoVo> list = baseMapper.selectVoList(lqw);
        list.forEach(this::fillExtraFields);
        return list;
    }

    /**
     * 填充额外字段
     */
    private void fillExtraFields(ThirdUnitsProjectInfoVo vo) {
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

    private LambdaQueryWrapper<ThirdUnitsProjectInfo> buildQueryWrapper(ThirdUnitsProjectInfoBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ThirdUnitsProjectInfo> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(ThirdUnitsProjectInfo::getId);
        lqw.eq(StringUtils.isNotBlank(bo.getProjectCode()), ThirdUnitsProjectInfo::getProjectCode, bo.getProjectCode());
        lqw.like(StringUtils.isNotBlank(bo.getProjectName()), ThirdUnitsProjectInfo::getProjectName, bo.getProjectName());
        lqw.eq(bo.getThirdUnitId() != null, ThirdUnitsProjectInfo::getThirdUnitId, bo.getThirdUnitId());
        lqw.eq(StringUtils.isNotBlank(bo.getOwner()), ThirdUnitsProjectInfo::getOwner, bo.getOwner());
        lqw.eq(StringUtils.isNotBlank(bo.getOwnerTel()), ThirdUnitsProjectInfo::getOwnerTel, bo.getOwnerTel());
        lqw.eq(bo.getProjectStatus() != null, ThirdUnitsProjectInfo::getProjectStatus, bo.getProjectStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getFilingAuthority()), ThirdUnitsProjectInfo::getFilingAuthority, bo.getFilingAuthority());
        lqw.eq(bo.getStartTime() != null, ThirdUnitsProjectInfo::getStartTime, bo.getStartTime());
        lqw.eq(bo.getEndTime() != null, ThirdUnitsProjectInfo::getEndTime, bo.getEndTime());
        lqw.eq(StringUtils.isNotBlank(bo.getProjectMoney()), ThirdUnitsProjectInfo::getProjectMoney, bo.getProjectMoney());
        lqw.eq(StringUtils.isNotBlank(bo.getProjectAddress()), ThirdUnitsProjectInfo::getProjectAddress, bo.getProjectAddress());
        lqw.eq(StringUtils.isNotBlank(bo.getProjectContent()), ThirdUnitsProjectInfo::getProjectContent, bo.getProjectContent());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), ThirdUnitsProjectInfo::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增第三方单位项目基本信息
     *
     * @param bo 第三方单位项目基本信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(ThirdUnitsProjectInfoBo bo) {
        ThirdUnitsProjectInfo add = MapstructUtils.convert(bo, ThirdUnitsProjectInfo.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改第三方单位项目基本信息
     *
     * @param bo 第三方单位项目基本信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(ThirdUnitsProjectInfoBo bo) {
        ThirdUnitsProjectInfo update = MapstructUtils.convert(bo, ThirdUnitsProjectInfo.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ThirdUnitsProjectInfo entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除第三方单位项目基本信息信息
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
