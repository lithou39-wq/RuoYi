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
import org.dromara.domain.vo.BaseDutyManageVo;
import org.springframework.stereotype.Service;
import org.dromara.domain.bo.BaseDutyRecordBo;
import org.dromara.domain.vo.BaseDutyRecordVo;
import org.dromara.domain.BaseDutyRecord;
import org.dromara.mapper.BaseDutyRecordMapper;
import org.dromara.service.IBaseDutyRecordService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 值班记录Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class BaseDutyRecordServiceImpl implements IBaseDutyRecordService {

    private final BaseDutyRecordMapper baseMapper;
    private final BaseDutyManageServiceImpl baseDutyManageService;
    /**
     * 查询值班记录
     *
     * @param id 主键
     * @return 值班记录
     */
    @Override
    public BaseDutyRecordVo queryById(Long id){
        BaseDutyRecordVo baseDutyRecordVo = baseMapper.selectVoById(id);
        fillExtraFields(baseDutyRecordVo);
        return baseDutyRecordVo;
    }

    /**
     * 分页查询值班记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 值班记录分页列表
     */
    @Override
    public TableDataInfo<BaseDutyRecordVo> queryPageList(BaseDutyRecordBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<BaseDutyRecord> lqw = buildQueryWrapper(bo);
        Page<BaseDutyRecordVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        result.getRecords().forEach(this::fillExtraFields);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的值班记录列表
     *
     * @param bo 查询条件
     * @return 值班记录列表
     */
    @Override
    public List<BaseDutyRecordVo> queryList(BaseDutyRecordBo bo) {
        LambdaQueryWrapper<BaseDutyRecord> lqw = buildQueryWrapper(bo);
        List<BaseDutyRecordVo> list = baseMapper.selectVoList(lqw);
        list.forEach(this::fillExtraFields);
        return list;
    }

    /**
     * 填充额外字段
     */
    private void fillExtraFields(BaseDutyRecordVo vo) {
        if (vo == null) {
            return;
        }
        if (vo.getDutyId() != null) {
            BaseDutyManageVo baseDutyManageVo = baseDutyManageService.queryById(vo.getDutyId());
            vo.setBaseDutyManageVo(baseDutyManageVo);
        }
    }

    private LambdaQueryWrapper<BaseDutyRecord> buildQueryWrapper(BaseDutyRecordBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<BaseDutyRecord> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(BaseDutyRecord::getId);
        lqw.eq(bo.getDutyId() != null, BaseDutyRecord::getDutyId, bo.getDutyId());
        lqw.eq(bo.getWorkerStatus() != null, BaseDutyRecord::getWorkerStatus, bo.getWorkerStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkRecord()), BaseDutyRecord::getWorkRecord, bo.getWorkRecord());
        lqw.eq(StringUtils.isNotBlank(bo.getHandoverContent()), BaseDutyRecord::getHandoverContent, bo.getHandoverContent());
        lqw.eq(StringUtils.isNotBlank(bo.getPrecautions()), BaseDutyRecord::getPrecautions, bo.getPrecautions());
        lqw.eq(StringUtils.isNotBlank(bo.getLeaderInstructions()), BaseDutyRecord::getLeaderInstructions, bo.getLeaderInstructions());
        lqw.eq(StringUtils.isNotBlank(bo.getImportantItems()), BaseDutyRecord::getImportantItems, bo.getImportantItems());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkContent()), BaseDutyRecord::getWorkContent, bo.getWorkContent());
        lqw.eq(StringUtils.isNotBlank(bo.getDutyAttachment()), BaseDutyRecord::getDutyAttachment, bo.getDutyAttachment());
        lqw.eq(bo.getDeptId() != null, BaseDutyRecord::getDeptId, bo.getDeptId());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), BaseDutyRecord::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增值班记录
     *
     * @param bo 值班记录
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(BaseDutyRecordBo bo) {
        BaseDutyRecord add = MapstructUtils.convert(bo, BaseDutyRecord.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改值班记录
     *
     * @param bo 值班记录
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(BaseDutyRecordBo bo) {
        BaseDutyRecord update = MapstructUtils.convert(bo, BaseDutyRecord.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(BaseDutyRecord entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除值班记录信息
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
