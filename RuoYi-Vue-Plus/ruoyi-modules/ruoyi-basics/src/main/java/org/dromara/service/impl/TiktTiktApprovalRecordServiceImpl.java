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
import org.dromara.domain.*;
import org.dromara.mapper.*;
import org.springframework.stereotype.Service;
import org.dromara.domain.bo.TiktTiktApprovalRecordBo;
import org.dromara.domain.vo.TiktTiktApprovalRecordVo;
import org.dromara.domain.TiktTiktApprovalRecord;
import org.dromara.mapper.TiktTiktApprovalRecordMapper;
import org.dromara.service.ITiktTiktApprovalRecordService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 审批流转记录Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-21
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class TiktTiktApprovalRecordServiceImpl implements ITiktTiktApprovalRecordService {

    private final TiktTiktApprovalRecordMapper baseMapper;
    private final TiktTitkFireMapper tiktTitkFireMapper;
    private final TiktTitkSpaceMapper tiktTitkSpaceMapper;
    private final TiktTitkBlindMapper tiktTitkBlindMapper;
    private final TiktTitkHighMapper tiktTitkHighMapper;
    private final TiktTitkLiftMapper tiktTitkLiftMapper;
    private final TiktTitkElectricMapper tiktTitkElectricMapper;
    private final TiktTitkGroundMapper tiktTitkGroundMapper;
    private final TiktTitkBreakerMapper tiktTitkBreakerMapper;

    /**
     * 查询审批流转记录
     *
     * @param id 主键
     * @return 审批流转记录
     */
    @Override
    public TiktTiktApprovalRecordVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询审批流转记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 审批流转记录分页列表
     */
    @Override
    public TableDataInfo<TiktTiktApprovalRecordVo> queryPageList(TiktTiktApprovalRecordBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<TiktTiktApprovalRecord> lqw = buildQueryWrapper(bo);
        Page<TiktTiktApprovalRecordVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的审批流转记录列表
     *
     * @param bo 查询条件
     * @return 审批流转记录列表
     */
    @Override
    public List<TiktTiktApprovalRecordVo> queryList(TiktTiktApprovalRecordBo bo) {
        LambdaQueryWrapper<TiktTiktApprovalRecord> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<TiktTiktApprovalRecord> buildQueryWrapper(TiktTiktApprovalRecordBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<TiktTiktApprovalRecord> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(TiktTiktApprovalRecord::getId);
        lqw.eq(bo.getTicketType() != null, TiktTiktApprovalRecord::getTicketType, bo.getTicketType());
        lqw.eq(bo.getTicketId() != null, TiktTiktApprovalRecord::getTicketId, bo.getTicketId());
        lqw.eq(bo.getNodeNo() != null, TiktTiktApprovalRecord::getNodeNo, bo.getNodeNo());
        lqw.like(StringUtils.isNotBlank(bo.getNodeName()), TiktTiktApprovalRecord::getNodeName, bo.getNodeName());
        lqw.eq(bo.getHzwclqk() != null, TiktTiktApprovalRecord::getHzwclqk, bo.getHzwclqk());
        lqw.eq(StringUtils.isNotBlank(bo.getReviewer()), TiktTiktApprovalRecord::getReviewer, bo.getReviewer());
        lqw.eq(StringUtils.isNotBlank(bo.getReviewSign()), TiktTiktApprovalRecord::getReviewSign, bo.getReviewSign());
        lqw.eq(StringUtils.isNotBlank(bo.getOpinion()), TiktTiktApprovalRecord::getOpinion, bo.getOpinion());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), TiktTiktApprovalRecord::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增审批流转记录
     *
     * @param bo 审批流转记录
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(TiktTiktApprovalRecordBo bo) {
        TiktTiktApprovalRecord add = MapstructUtils.convert(bo, TiktTiktApprovalRecord.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改审批流转记录
     *
     * @param bo 审批流转记录
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(TiktTiktApprovalRecordBo bo) {
        TiktTiktApprovalRecord update = MapstructUtils.convert(bo, TiktTiktApprovalRecord.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(TiktTiktApprovalRecord entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除审批流转记录信息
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
    public Boolean batchAdd(List<TiktTiktApprovalRecordBo> bo) {
        if (bo == null || bo.isEmpty()) {
            return false;
        }
        List<TiktTiktApprovalRecord> convert = MapstructUtils.convert(bo, TiktTiktApprovalRecord.class);
        baseMapper.insertBatch(convert);

        // 获取第一个记录的信息来更新主单状态
        TiktTiktApprovalRecordBo first = bo.get(0);
        Long ticketId = first.getTicketId();
        Long ticketType = first.getTicketType();
        if (ticketId == null || ticketType == null) {
            return true;
        }

        // 修改主单状态为：3=已验收
        Long status = 3L;
        switch (ticketType.intValue()) {
            case 1 -> {
                TiktTitkFire fire = new TiktTitkFire();
                fire.setId(ticketId);
                fire.setTicketStatus(status);
                tiktTitkFireMapper.updateById(fire);
            }
            case 2 -> {
                TiktTitkSpace space = new TiktTitkSpace();
                space.setId(ticketId);
                space.setTicketStatus(status);
                tiktTitkSpaceMapper.updateById(space);
            }
            case 3 -> {
                TiktTitkBlind blind = new TiktTitkBlind();
                blind.setId(ticketId);
                blind.setTicketStatus(status);
                tiktTitkBlindMapper.updateById(blind);
            }
            case 4 -> {
                TiktTitkHigh high = new TiktTitkHigh();
                high.setId(ticketId);
                high.setTicketStatus(status);
                tiktTitkHighMapper.updateById(high);
            }
            case 5 -> {
                TiktTitkLift lift = new TiktTitkLift();
                lift.setId(ticketId);
                lift.setTicketStatus(status);
                tiktTitkLiftMapper.updateById(lift);
            }
            case 6 -> {
                TiktTitkElectric electric = new TiktTitkElectric();
                electric.setId(ticketId);
                electric.setTicketStatus(status);
                tiktTitkElectricMapper.updateById(electric);
            }
            case 7 -> {
                TiktTitkGround ground = new TiktTitkGround();
                ground.setId(ticketId);
                ground.setTicketStatus(status);
                tiktTitkGroundMapper.updateById(ground);
            }
            case 8 -> {
                TiktTitkBreaker breaker = new TiktTitkBreaker();
                breaker.setId(ticketId);
                breaker.setTicketStatus(status);
                tiktTitkBreakerMapper.updateById(breaker);
            }
            default -> log.warn("未知的作业票类型: {}", ticketType);
        }
        return true;
    }
}
