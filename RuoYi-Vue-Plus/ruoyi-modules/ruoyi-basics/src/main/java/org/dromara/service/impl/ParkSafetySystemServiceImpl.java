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
import org.dromara.domain.bo.ParkSafetySystemBo;
import org.dromara.domain.vo.ParkSafetySystemVo;
import org.dromara.domain.ParkSafetySystem;
import org.dromara.mapper.ParkSafetySystemMapper;
import org.dromara.service.IParkSafetySystemService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 园区安全管理体系Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-18
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class ParkSafetySystemServiceImpl implements IParkSafetySystemService {

    private final ParkSafetySystemMapper baseMapper;

    /**
     * 查询园区安全管理体系
     *
     * @param id 主键
     * @return 园区安全管理体系
     */
    @Override
    public ParkSafetySystemVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询园区安全管理体系列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 园区安全管理体系分页列表
     */
    @Override
    public TableDataInfo<ParkSafetySystemVo> queryPageList(ParkSafetySystemBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ParkSafetySystem> lqw = buildQueryWrapper(bo);
        Page<ParkSafetySystemVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的园区安全管理体系列表
     *
     * @param bo 查询条件
     * @return 园区安全管理体系列表
     */
    @Override
    public List<ParkSafetySystemVo> queryList(ParkSafetySystemBo bo) {
        LambdaQueryWrapper<ParkSafetySystem> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ParkSafetySystem> buildQueryWrapper(ParkSafetySystemBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ParkSafetySystem> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(ParkSafetySystem::getId);
        lqw.like(StringUtils.isNotBlank(bo.getGroupName()), ParkSafetySystem::getGroupName, bo.getGroupName());
        lqw.eq(bo.getLevel() != null, ParkSafetySystem::getLevel, bo.getLevel());
        lqw.eq(bo.getSerialNumber() != null, ParkSafetySystem::getSerialNumber, bo.getSerialNumber());
        lqw.like(StringUtils.isNotBlank(bo.getFileName()), ParkSafetySystem::getFileName, bo.getFileName());
        lqw.eq(StringUtils.isNotBlank(bo.getAttachment()), ParkSafetySystem::getAttachment, bo.getAttachment());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), ParkSafetySystem::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增园区安全管理体系
     *
     * @param bo 园区安全管理体系
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(ParkSafetySystemBo bo) {
        ParkSafetySystem add = MapstructUtils.convert(bo, ParkSafetySystem.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改园区安全管理体系
     *
     * @param bo 园区安全管理体系
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(ParkSafetySystemBo bo) {
        ParkSafetySystem update = MapstructUtils.convert(bo, ParkSafetySystem.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ParkSafetySystem entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除园区安全管理体系信息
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
