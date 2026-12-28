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
import org.dromara.domain.bo.TiktTiktCheckRecordBo;
import org.dromara.domain.vo.TiktTiktCheckRecordVo;
import org.dromara.domain.TiktTiktCheckRecord;
import org.dromara.mapper.TiktTiktCheckRecordMapper;
import org.dromara.service.ITiktTiktCheckRecordService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 作业票抽查记录Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-24
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class TiktTiktCheckRecordServiceImpl implements ITiktTiktCheckRecordService {

    private final TiktTiktCheckRecordMapper baseMapper;

    /**
     * 查询作业票抽查记录
     *
     * @param id 主键
     * @return 作业票抽查记录
     */
    @Override
    public TiktTiktCheckRecordVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询作业票抽查记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 作业票抽查记录分页列表
     */
    @Override
    public TableDataInfo<TiktTiktCheckRecordVo> queryPageList(TiktTiktCheckRecordBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<TiktTiktCheckRecord> lqw = buildQueryWrapper(bo);
        Page<TiktTiktCheckRecordVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的作业票抽查记录列表
     *
     * @param bo 查询条件
     * @return 作业票抽查记录列表
     */
    @Override
    public List<TiktTiktCheckRecordVo> queryList(TiktTiktCheckRecordBo bo) {
        LambdaQueryWrapper<TiktTiktCheckRecord> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<TiktTiktCheckRecord> buildQueryWrapper(TiktTiktCheckRecordBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<TiktTiktCheckRecord> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(TiktTiktCheckRecord::getId);
        lqw.eq(bo.getTicketType() != null, TiktTiktCheckRecord::getTicketType, bo.getTicketType());
        lqw.eq(bo.getTicketId() != null, TiktTiktCheckRecord::getTicketId, bo.getTicketId());
        lqw.eq(StringUtils.isNotBlank(bo.getChecker()), TiktTiktCheckRecord::getChecker, bo.getChecker());
        lqw.eq(StringUtils.isNotBlank(bo.getCheckPosition()), TiktTiktCheckRecord::getCheckPosition, bo.getCheckPosition());
        lqw.eq(bo.getXcjd() != null, TiktTiktCheckRecord::getXcjd, bo.getXcjd());
        lqw.eq(bo.getRiskResult() != null, TiktTiktCheckRecord::getRiskResult, bo.getRiskResult());
        lqw.eq(bo.getMeasureResult() != null, TiktTiktCheckRecord::getMeasureResult, bo.getMeasureResult());
        lqw.eq(bo.getTiktResult() != null, TiktTiktCheckRecord::getTiktResult, bo.getTiktResult());
        lqw.eq(bo.getIsViolation() != null, TiktTiktCheckRecord::getIsViolation, bo.getIsViolation());
        lqw.eq(StringUtils.isNotBlank(bo.getViolationPerson()), TiktTiktCheckRecord::getViolationPerson, bo.getViolationPerson());
        lqw.eq(StringUtils.isNotBlank(bo.getViolationType()), TiktTiktCheckRecord::getViolationType, bo.getViolationType());
        lqw.eq(bo.getIsDanger() != null, TiktTiktCheckRecord::getIsDanger, bo.getIsDanger());
        lqw.like(StringUtils.isNotBlank(bo.getDangerName()), TiktTiktCheckRecord::getDangerName, bo.getDangerName());
        lqw.eq(StringUtils.isNotBlank(bo.getDangerContent()), TiktTiktCheckRecord::getDangerContent, bo.getDangerContent());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), TiktTiktCheckRecord::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增作业票抽查记录
     *
     * @param bo 作业票抽查记录
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(TiktTiktCheckRecordBo bo) {
        TiktTiktCheckRecord add = MapstructUtils.convert(bo, TiktTiktCheckRecord.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改作业票抽查记录
     *
     * @param bo 作业票抽查记录
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(TiktTiktCheckRecordBo bo) {
        TiktTiktCheckRecord update = MapstructUtils.convert(bo, TiktTiktCheckRecord.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(TiktTiktCheckRecord entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除作业票抽查记录信息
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
