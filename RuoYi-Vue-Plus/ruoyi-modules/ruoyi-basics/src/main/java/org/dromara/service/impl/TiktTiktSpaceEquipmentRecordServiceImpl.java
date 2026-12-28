package org.dromara.service.impl;

import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.domain.TiktTiktSafeMeasure;
import org.springframework.stereotype.Service;
import org.dromara.domain.bo.TiktTiktSpaceEquipmentRecordBo;
import org.dromara.domain.vo.TiktTiktSpaceEquipmentRecordVo;
import org.dromara.domain.TiktTiktSpaceEquipmentRecord;
import org.dromara.mapper.TiktTiktSpaceEquipmentRecordMapper;
import org.dromara.service.ITiktTiktSpaceEquipmentRecordService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 受限空间器具记录Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-24
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class TiktTiktSpaceEquipmentRecordServiceImpl implements ITiktTiktSpaceEquipmentRecordService {

    private final TiktTiktSpaceEquipmentRecordMapper baseMapper;

    /**
     * 查询受限空间器具记录
     *
     * @param id 主键
     * @return 受限空间器具记录
     */
    @Override
    public TiktTiktSpaceEquipmentRecordVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询受限空间器具记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 受限空间器具记录分页列表
     */
    @Override
    public TableDataInfo<TiktTiktSpaceEquipmentRecordVo> queryPageList(TiktTiktSpaceEquipmentRecordBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<TiktTiktSpaceEquipmentRecord> lqw = buildQueryWrapper(bo);
        Page<TiktTiktSpaceEquipmentRecordVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的受限空间器具记录列表
     *
     * @param bo 查询条件
     * @return 受限空间器具记录列表
     */
    @Override
    public List<TiktTiktSpaceEquipmentRecordVo> queryList(TiktTiktSpaceEquipmentRecordBo bo) {
        LambdaQueryWrapper<TiktTiktSpaceEquipmentRecord> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<TiktTiktSpaceEquipmentRecord> buildQueryWrapper(TiktTiktSpaceEquipmentRecordBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<TiktTiktSpaceEquipmentRecord> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(TiktTiktSpaceEquipmentRecord::getId);
        lqw.eq(bo.getTicketid() != null, TiktTiktSpaceEquipmentRecord::getTicketid, bo.getTicketid());
        lqw.eq(bo.getEnterTime() != null, TiktTiktSpaceEquipmentRecord::getEnterTime, bo.getEnterTime());
        lqw.eq(bo.getOutTime() != null, TiktTiktSpaceEquipmentRecord::getOutTime, bo.getOutTime());
        lqw.like(StringUtils.isNotBlank(bo.getToolsName()), TiktTiktSpaceEquipmentRecord::getToolsName, bo.getToolsName());
        lqw.eq(bo.getNumber() != null, TiktTiktSpaceEquipmentRecord::getNumber, bo.getNumber());
        lqw.eq(StringUtils.isNotBlank(bo.getConfirmerSign()), TiktTiktSpaceEquipmentRecord::getConfirmerSign, bo.getConfirmerSign());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), TiktTiktSpaceEquipmentRecord::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增受限空间器具记录
     *
     * @param bo 受限空间器具记录
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(TiktTiktSpaceEquipmentRecordBo bo) {
        TiktTiktSpaceEquipmentRecord add = MapstructUtils.convert(bo, TiktTiktSpaceEquipmentRecord.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改受限空间器具记录
     *
     * @param bo 受限空间器具记录
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(TiktTiktSpaceEquipmentRecordBo bo) {
        TiktTiktSpaceEquipmentRecord update = MapstructUtils.convert(bo, TiktTiktSpaceEquipmentRecord.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(TiktTiktSpaceEquipmentRecord entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除受限空间器具记录信息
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

    @Override
    public Boolean batchAdd(List<TiktTiktSpaceEquipmentRecordBo> bo) {
        if (bo == null || bo.isEmpty()) {
            throw new ServiceException("工器具不能为空");
        }
        LambdaQueryWrapper<TiktTiktSpaceEquipmentRecord> objectLambdaQueryWrapper = new LambdaQueryWrapper<>();
        objectLambdaQueryWrapper.eq(TiktTiktSpaceEquipmentRecord::getTicketid, bo.get(0).getTicketid());
        baseMapper.delete(objectLambdaQueryWrapper);
        List<TiktTiktSpaceEquipmentRecord> convert = MapstructUtils.convert(bo, TiktTiktSpaceEquipmentRecord.class);
        baseMapper.insertBatch(convert);
        return true;
    }
}
