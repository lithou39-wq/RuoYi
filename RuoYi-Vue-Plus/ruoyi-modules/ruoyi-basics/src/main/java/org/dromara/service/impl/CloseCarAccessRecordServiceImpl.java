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
import org.dromara.domain.bo.CloseCarAccessRecordBo;
import org.dromara.domain.vo.CloseCarAccessRecordVo;
import org.dromara.domain.CloseCarAccessRecord;
import org.dromara.mapper.CloseCarAccessRecordMapper;
import org.dromara.service.ICloseCarAccessRecordService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 车辆通行记录Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class CloseCarAccessRecordServiceImpl implements ICloseCarAccessRecordService {

    private final CloseCarAccessRecordMapper baseMapper;

    /**
     * 查询车辆通行记录
     *
     * @param id 主键
     * @return 车辆通行记录
     */
    @Override
    public CloseCarAccessRecordVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询车辆通行记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 车辆通行记录分页列表
     */
    @Override
    public TableDataInfo<CloseCarAccessRecordVo> queryPageList(CloseCarAccessRecordBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CloseCarAccessRecord> lqw = buildQueryWrapper(bo);
        Page<CloseCarAccessRecordVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的车辆通行记录列表
     *
     * @param bo 查询条件
     * @return 车辆通行记录列表
     */
    @Override
    public List<CloseCarAccessRecordVo> queryList(CloseCarAccessRecordBo bo) {
        LambdaQueryWrapper<CloseCarAccessRecord> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<CloseCarAccessRecord> buildQueryWrapper(CloseCarAccessRecordBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<CloseCarAccessRecord> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(CloseCarAccessRecord::getId);
        lqw.like(StringUtils.isNotBlank(bo.getBarriergateName()), CloseCarAccessRecord::getBarriergateName, bo.getBarriergateName());
        lqw.eq(StringUtils.isNotBlank(bo.getCarNo()), CloseCarAccessRecord::getCarNo, bo.getCarNo());
        lqw.eq(bo.getCarType() != null, CloseCarAccessRecord::getCarType, bo.getCarType());
        lqw.eq(StringUtils.isNotBlank(bo.getCarColor()), CloseCarAccessRecord::getCarColor, bo.getCarColor());
        lqw.eq(bo.getInOrOut() != null, CloseCarAccessRecord::getInOrOut, bo.getInOrOut());
        lqw.eq(bo.getTime() != null, CloseCarAccessRecord::getTime, bo.getTime());
        lqw.eq(StringUtils.isNotBlank(bo.getPic()), CloseCarAccessRecord::getPic, bo.getPic());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), CloseCarAccessRecord::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增车辆通行记录
     *
     * @param bo 车辆通行记录
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(CloseCarAccessRecordBo bo) {
        CloseCarAccessRecord add = MapstructUtils.convert(bo, CloseCarAccessRecord.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改车辆通行记录
     *
     * @param bo 车辆通行记录
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(CloseCarAccessRecordBo bo) {
        CloseCarAccessRecord update = MapstructUtils.convert(bo, CloseCarAccessRecord.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(CloseCarAccessRecord entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除车辆通行记录信息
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
