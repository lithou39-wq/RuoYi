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
import org.dromara.domain.bo.ClosePersonAccessRecordBo;
import org.dromara.domain.vo.ClosePersonAccessRecordVo;
import org.dromara.domain.ClosePersonAccessRecord;
import org.dromara.mapper.ClosePersonAccessRecordMapper;
import org.dromara.service.IClosePersonAccessRecordService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 人员通行记录Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class ClosePersonAccessRecordServiceImpl implements IClosePersonAccessRecordService {

    private final ClosePersonAccessRecordMapper baseMapper;

    /**
     * 查询人员通行记录
     *
     * @param id 主键
     * @return 人员通行记录
     */
    @Override
    public ClosePersonAccessRecordVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询人员通行记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 人员通行记录分页列表
     */
    @Override
    public TableDataInfo<ClosePersonAccessRecordVo> queryPageList(ClosePersonAccessRecordBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ClosePersonAccessRecord> lqw = buildQueryWrapper(bo);
        Page<ClosePersonAccessRecordVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的人员通行记录列表
     *
     * @param bo 查询条件
     * @return 人员通行记录列表
     */
    @Override
    public List<ClosePersonAccessRecordVo> queryList(ClosePersonAccessRecordBo bo) {
        LambdaQueryWrapper<ClosePersonAccessRecord> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ClosePersonAccessRecord> buildQueryWrapper(ClosePersonAccessRecordBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ClosePersonAccessRecord> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(ClosePersonAccessRecord::getId);
        lqw.like(StringUtils.isNotBlank(bo.getBarriergateName()), ClosePersonAccessRecord::getBarriergateName, bo.getBarriergateName());
        lqw.like(StringUtils.isNotBlank(bo.getPersonName()), ClosePersonAccessRecord::getPersonName, bo.getPersonName());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkOrg()), ClosePersonAccessRecord::getWorkOrg, bo.getWorkOrg());
        lqw.eq(bo.getInOrOut() != null, ClosePersonAccessRecord::getInOrOut, bo.getInOrOut());
        lqw.eq(bo.getTime() != null, ClosePersonAccessRecord::getTime, bo.getTime());
        lqw.eq(StringUtils.isNotBlank(bo.getPic()), ClosePersonAccessRecord::getPic, bo.getPic());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), ClosePersonAccessRecord::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增人员通行记录
     *
     * @param bo 人员通行记录
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(ClosePersonAccessRecordBo bo) {
        ClosePersonAccessRecord add = MapstructUtils.convert(bo, ClosePersonAccessRecord.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改人员通行记录
     *
     * @param bo 人员通行记录
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(ClosePersonAccessRecordBo bo) {
        ClosePersonAccessRecord update = MapstructUtils.convert(bo, ClosePersonAccessRecord.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ClosePersonAccessRecord entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除人员通行记录信息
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
