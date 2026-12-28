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

import org.springframework.stereotype.Service;
import org.dromara.domain.bo.BaseLoadingPlatformBo;
import org.dromara.domain.vo.BaseLoadingPlatformVo;
import org.dromara.domain.BaseLoadingPlatform;
import org.dromara.mapper.BaseLoadingPlatformMapper;
import org.dromara.service.IBaseLoadingPlatformService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 装卸台信息Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-13
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class BaseLoadingPlatformServiceImpl implements IBaseLoadingPlatformService {

    private final BaseLoadingPlatformMapper baseMapper;
    private final DeptService deptService;
    private final BaseDangerServiceImpl baseDangerService;

    /**
     * 查询装卸台信息
     *
     * @param id 主键
     * @return 装卸台信息
     */
    @Override
    public BaseLoadingPlatformVo queryById(Long id){
        BaseLoadingPlatformVo baseLoadingPlatformVo = baseMapper.selectVoById(id);
        fillExtraFields(baseLoadingPlatformVo);
        return baseLoadingPlatformVo;
    }

    /**
     * 分页查询装卸台信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 装卸台信息分页列表
     */
    @Override
    public TableDataInfo<BaseLoadingPlatformVo> queryPageList(BaseLoadingPlatformBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<BaseLoadingPlatform> lqw = buildQueryWrapper(bo);
        Page<BaseLoadingPlatformVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        result.getRecords().forEach(this::fillExtraFields);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的装卸台信息列表
     *
     * @param bo 查询条件
     * @return 装卸台信息列表
     */
    @Override
    public List<BaseLoadingPlatformVo> queryList(BaseLoadingPlatformBo bo) {
        LambdaQueryWrapper<BaseLoadingPlatform> lqw = buildQueryWrapper(bo);
        List<BaseLoadingPlatformVo> list = baseMapper.selectVoList(lqw);
        list.forEach(this::fillExtraFields);
        return list;
    }

    /**
     * 填充额外字段
     */
    private void fillExtraFields(BaseLoadingPlatformVo vo) {
        if (vo == null) {
            return;
        }
        if (vo.getDeptId() != null) {
            String s = deptService.selectDeptNameByIds(vo.getDeptId().toString());
            vo.setDeptName(s);
        }
        if (vo.getDangerId() != null) {
            BaseDangerVo baseDangerVo = baseDangerService.queryById(vo.getDangerId());
            if (baseDangerVo != null) {
                vo.setHazardName(baseDangerVo.getHazardName());
            }
        }
    }

    private LambdaQueryWrapper<BaseLoadingPlatform> buildQueryWrapper(BaseLoadingPlatformBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<BaseLoadingPlatform> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(BaseLoadingPlatform::getId);
        lqw.like(StringUtils.isNotBlank(bo.getLoadingPlatformName()), BaseLoadingPlatform::getLoadingPlatformName, bo.getLoadingPlatformName());
        lqw.eq(StringUtils.isNotBlank(bo.getLoadingPlatformCode()), BaseLoadingPlatform::getLoadingPlatformCode, bo.getLoadingPlatformCode());
        lqw.eq(bo.getDangerId() != null, BaseLoadingPlatform::getDangerId, bo.getDangerId());
        lqw.eq(bo.getStoreType() != null, BaseLoadingPlatform::getStoreType, bo.getStoreType());
        lqw.eq(bo.getStartDate() != null, BaseLoadingPlatform::getStartDate, bo.getStartDate());
        lqw.eq(bo.getBuildDate() != null, BaseLoadingPlatform::getBuildDate, bo.getBuildDate());
        lqw.like(StringUtils.isNotBlank(bo.getCasName()), BaseLoadingPlatform::getCasName, bo.getCasName());
        lqw.eq(StringUtils.isNotBlank(bo.getCasNo()), BaseLoadingPlatform::getCasNo, bo.getCasNo());
        lqw.eq(StringUtils.isNotBlank(bo.getAddress()), BaseLoadingPlatform::getAddress, bo.getAddress());
        lqw.eq(StringUtils.isNotBlank(bo.getGeo()), BaseLoadingPlatform::getGeo, bo.getGeo());
        lqw.eq(bo.getRunningStatus() != null, BaseLoadingPlatform::getRunningStatus, bo.getRunningStatus());
        lqw.eq(bo.getDeptId() != null, BaseLoadingPlatform::getDeptId, bo.getDeptId());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), BaseLoadingPlatform::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增装卸台信息
     *
     * @param bo 装卸台信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(BaseLoadingPlatformBo bo) {
        BaseLoadingPlatform add = MapstructUtils.convert(bo, BaseLoadingPlatform.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改装卸台信息
     *
     * @param bo 装卸台信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(BaseLoadingPlatformBo bo) {
        BaseLoadingPlatform update = MapstructUtils.convert(bo, BaseLoadingPlatform.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(BaseLoadingPlatform entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除装卸台信息信息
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
