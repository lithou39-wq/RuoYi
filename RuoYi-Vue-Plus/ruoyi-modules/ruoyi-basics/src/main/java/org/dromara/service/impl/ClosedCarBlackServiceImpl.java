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
import org.dromara.domain.ClosedCheckpoint;
import org.springframework.stereotype.Service;
import org.dromara.domain.bo.ClosedCarBlackBo;
import org.dromara.domain.vo.ClosedCarBlackVo;
import org.dromara.domain.ClosedCarBlack;
import org.dromara.mapper.ClosedCarBlackMapper;
import org.dromara.service.IClosedCarBlackService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 车辆黑名单信息Service业务层处理
 *
 * @author Lion Li
 * @date 2026-06-23
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class ClosedCarBlackServiceImpl implements IClosedCarBlackService {

    private final ClosedCarBlackMapper baseMapper;

    /**
     * 查询车辆黑名单信息
     *
     * @param id 主键
     * @return 车辆黑名单信息
     */
    @Override
    public ClosedCarBlackVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询车辆黑名单信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 车辆黑名单信息分页列表
     */
    @Override
    public TableDataInfo<ClosedCarBlackVo> queryPageList(ClosedCarBlackBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ClosedCarBlack> lqw = buildQueryWrapper(bo);
        Page<ClosedCarBlackVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的车辆黑名单信息列表
     *
     * @param bo 查询条件
     * @return 车辆黑名单信息列表
     */
    @Override
    public List<ClosedCarBlackVo> queryList(ClosedCarBlackBo bo) {
        LambdaQueryWrapper<ClosedCarBlack> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ClosedCarBlack> buildQueryWrapper(ClosedCarBlackBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ClosedCarBlack> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(ClosedCarBlack::getId);
        lqw.eq(bo.getCarId() != null, ClosedCarBlack::getCarId, bo.getCarId());
        lqw.eq(bo.getStartDate() != null, ClosedCarBlack::getStartDate, bo.getStartDate());
        lqw.eq(bo.getEndDate() != null, ClosedCarBlack::getEndDate, bo.getEndDate());
        lqw.eq(StringUtils.isNotBlank(bo.getReason()), ClosedCarBlack::getReason, bo.getReason());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), ClosedCarBlack::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增车辆黑名单信息
     *
     * @param bo 车辆黑名单信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(ClosedCarBlackBo bo) {
        ClosedCarBlack add = MapstructUtils.convert(bo, ClosedCarBlack.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改车辆黑名单信息
     *
     * @param bo 车辆黑名单信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(ClosedCarBlackBo bo) {
        ClosedCarBlack update = MapstructUtils.convert(bo, ClosedCarBlack.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ClosedCarBlack entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除车辆黑名单信息信息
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
