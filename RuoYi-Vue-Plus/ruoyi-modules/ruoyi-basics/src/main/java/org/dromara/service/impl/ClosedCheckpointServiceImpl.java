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
import org.dromara.domain.CloseCarAccessRecord;
import org.springframework.stereotype.Service;
import org.dromara.domain.bo.ClosedCheckpointBo;
import org.dromara.domain.vo.ClosedCheckpointVo;
import org.dromara.domain.ClosedCheckpoint;
import org.dromara.mapper.ClosedCheckpointMapper;
import org.dromara.service.IClosedCheckpointService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 卡口管理Service业务层处理
 *
 * @author Lion Li
 * @date 2026-06-18
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class ClosedCheckpointServiceImpl implements IClosedCheckpointService {

    private final ClosedCheckpointMapper baseMapper;

    /**
     * 查询卡口管理
     *
     * @param id 主键
     * @return 卡口管理
     */
    @Override
    public ClosedCheckpointVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询卡口管理列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 卡口管理分页列表
     */
    @Override
    public TableDataInfo<ClosedCheckpointVo> queryPageList(ClosedCheckpointBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ClosedCheckpoint> lqw = buildQueryWrapper(bo);
        Page<ClosedCheckpointVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的卡口管理列表
     *
     * @param bo 查询条件
     * @return 卡口管理列表
     */
    @Override
    public List<ClosedCheckpointVo> queryList(ClosedCheckpointBo bo) {
        LambdaQueryWrapper<ClosedCheckpoint> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ClosedCheckpoint> buildQueryWrapper(ClosedCheckpointBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ClosedCheckpoint> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(ClosedCheckpoint::getId);
        lqw.like(StringUtils.isNotBlank(bo.getName()), ClosedCheckpoint::getName, bo.getName());
        lqw.eq(StringUtils.isNotBlank(bo.getCode()), ClosedCheckpoint::getCode, bo.getCode());
        lqw.eq(bo.getType() != null, ClosedCheckpoint::getType, bo.getType());
        lqw.eq(bo.getInOut() != null, ClosedCheckpoint::getInOut, bo.getInOut());
        lqw.eq(StringUtils.isNotBlank(bo.getLeader()), ClosedCheckpoint::getLeader, bo.getLeader());
        lqw.eq(StringUtils.isNotBlank(bo.getLeaderTel()), ClosedCheckpoint::getLeaderTel, bo.getLeaderTel());
        lqw.eq(StringUtils.isNotBlank(bo.getGeo()), ClosedCheckpoint::getGeo, bo.getGeo());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), ClosedCheckpoint::getStatus, bo.getStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), ClosedCheckpoint::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增卡口管理
     *
     * @param bo 卡口管理
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(ClosedCheckpointBo bo) {
        ClosedCheckpoint add = MapstructUtils.convert(bo, ClosedCheckpoint.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改卡口管理
     *
     * @param bo 卡口管理
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(ClosedCheckpointBo bo) {
        ClosedCheckpoint update = MapstructUtils.convert(bo, ClosedCheckpoint.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ClosedCheckpoint entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除卡口管理信息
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
