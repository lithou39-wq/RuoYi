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
import org.dromara.domain.bo.PrevGovCheckRecordBo;
import org.dromara.domain.vo.PrevGovCheckRecordVo;
import org.dromara.domain.PrevGovCheckRecord;
import org.dromara.mapper.PrevGovCheckRecordMapper;
import org.dromara.service.IPrevGovCheckRecordService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 专项检查记录Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PrevGovCheckRecordServiceImpl implements IPrevGovCheckRecordService {

    private final PrevGovCheckRecordMapper baseMapper;

    /**
     * 查询专项检查记录
     *
     * @param id 主键
     * @return 专项检查记录
     */
    @Override
    public PrevGovCheckRecordVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询专项检查记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 专项检查记录分页列表
     */
    @Override
    public TableDataInfo<PrevGovCheckRecordVo> queryPageList(PrevGovCheckRecordBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PrevGovCheckRecord> lqw = buildQueryWrapper(bo);
        Page<PrevGovCheckRecordVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的专项检查记录列表
     *
     * @param bo 查询条件
     * @return 专项检查记录列表
     */
    @Override
    public List<PrevGovCheckRecordVo> queryList(PrevGovCheckRecordBo bo) {
        LambdaQueryWrapper<PrevGovCheckRecord> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PrevGovCheckRecord> buildQueryWrapper(PrevGovCheckRecordBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PrevGovCheckRecord> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PrevGovCheckRecord::getId);
        lqw.eq(StringUtils.isNotBlank(bo.getHazardCode()), PrevGovCheckRecord::getHazardCode, bo.getHazardCode());
        lqw.eq(StringUtils.isNotBlank(bo.getGovTaskId()), PrevGovCheckRecord::getGovTaskId, bo.getGovTaskId());
        lqw.eq(bo.getCheckType() != null, PrevGovCheckRecord::getCheckType, bo.getCheckType());
        lqw.like(StringUtils.isNotBlank(bo.getGovTaskName()), PrevGovCheckRecord::getGovTaskName, bo.getGovTaskName());
        lqw.eq(bo.getCheckDate() != null, PrevGovCheckRecord::getCheckDate, bo.getCheckDate());
        lqw.eq(bo.getResultStatus() != null, PrevGovCheckRecord::getResultStatus, bo.getResultStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), PrevGovCheckRecord::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增专项检查记录
     *
     * @param bo 专项检查记录
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PrevGovCheckRecordBo bo) {
        PrevGovCheckRecord add = MapstructUtils.convert(bo, PrevGovCheckRecord.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改专项检查记录
     *
     * @param bo 专项检查记录
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PrevGovCheckRecordBo bo) {
        PrevGovCheckRecord update = MapstructUtils.convert(bo, PrevGovCheckRecord.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PrevGovCheckRecord entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除专项检查记录信息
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
