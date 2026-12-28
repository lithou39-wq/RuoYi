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
import org.dromara.domain.vo.ThirdUnitsProjectInfoVo;
import org.dromara.domain.vo.ThirdUnitsVo;
import org.springframework.stereotype.Service;
import org.dromara.domain.bo.ThirdUnitsViolationRecordsBo;
import org.dromara.domain.vo.ThirdUnitsViolationRecordsVo;
import org.dromara.domain.ThirdUnitsViolationRecords;
import org.dromara.mapper.ThirdUnitsViolationRecordsMapper;
import org.dromara.service.IThirdUnitsViolationRecordsService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 第三方违规记录登记Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class ThirdUnitsViolationRecordsServiceImpl implements IThirdUnitsViolationRecordsService {

    private final ThirdUnitsViolationRecordsMapper baseMapper;
    private final ThirdUnitsServiceImpl thirdUnitsService;

    /**
     * 查询第三方违规记录登记
     *
     * @param id 主键
     * @return 第三方违规记录登记
     */
    @Override
    public ThirdUnitsViolationRecordsVo queryById(Long id){
        ThirdUnitsViolationRecordsVo thirdUnitsViolationRecordsVo = baseMapper.selectVoById(id);
        fillExtraFields(thirdUnitsViolationRecordsVo);
        return thirdUnitsViolationRecordsVo;
    }

    /**
     * 分页查询第三方违规记录登记列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 第三方违规记录登记分页列表
     */
    @Override
    public TableDataInfo<ThirdUnitsViolationRecordsVo> queryPageList(ThirdUnitsViolationRecordsBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ThirdUnitsViolationRecords> lqw = buildQueryWrapper(bo);
        Page<ThirdUnitsViolationRecordsVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        result.getRecords().forEach(this::fillExtraFields);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的第三方违规记录登记列表
     *
     * @param bo 查询条件
     * @return 第三方违规记录登记列表
     */
    @Override
    public List<ThirdUnitsViolationRecordsVo> queryList(ThirdUnitsViolationRecordsBo bo) {
        LambdaQueryWrapper<ThirdUnitsViolationRecords> lqw = buildQueryWrapper(bo);
        List<ThirdUnitsViolationRecordsVo> list = baseMapper.selectVoList(lqw);
        list.forEach(this::fillExtraFields);
        return list;
    }

    /**
     * 填充额外字段
     */
    private void fillExtraFields(ThirdUnitsViolationRecordsVo vo) {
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

    private LambdaQueryWrapper<ThirdUnitsViolationRecords> buildQueryWrapper(ThirdUnitsViolationRecordsBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ThirdUnitsViolationRecords> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(ThirdUnitsViolationRecords::getId);
        lqw.eq(bo.getThirdUnitId() != null, ThirdUnitsViolationRecords::getThirdUnitId, bo.getThirdUnitId());
        lqw.eq(StringUtils.isNotBlank(bo.getPlace()), ThirdUnitsViolationRecords::getPlace, bo.getPlace());
        lqw.eq(StringUtils.isNotBlank(bo.getViolentDescribe()), ThirdUnitsViolationRecords::getViolentDescribe, bo.getViolentDescribe());
        lqw.eq(StringUtils.isNotBlank(bo.getDisposeProcess()), ThirdUnitsViolationRecords::getDisposeProcess, bo.getDisposeProcess());
        lqw.eq(bo.getStartTime() != null, ThirdUnitsViolationRecords::getStartTime, bo.getStartTime());
        lqw.eq(StringUtils.isNotBlank(bo.getSubmiter()), ThirdUnitsViolationRecords::getSubmiter, bo.getSubmiter());
        lqw.eq(StringUtils.isNotBlank(bo.getAnalyzeCause()), ThirdUnitsViolationRecords::getAnalyzeCause, bo.getAnalyzeCause());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), ThirdUnitsViolationRecords::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增第三方违规记录登记
     *
     * @param bo 第三方违规记录登记
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(ThirdUnitsViolationRecordsBo bo) {
        ThirdUnitsViolationRecords add = MapstructUtils.convert(bo, ThirdUnitsViolationRecords.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改第三方违规记录登记
     *
     * @param bo 第三方违规记录登记
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(ThirdUnitsViolationRecordsBo bo) {
        ThirdUnitsViolationRecords update = MapstructUtils.convert(bo, ThirdUnitsViolationRecords.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ThirdUnitsViolationRecords entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除第三方违规记录登记信息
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
