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
import org.dromara.domain.bo.BaseCompanyPromiseBo;
import org.dromara.domain.vo.BaseCompanyPromiseVo;
import org.dromara.domain.BaseCompanyPromise;
import org.dromara.mapper.BaseCompanyPromiseMapper;
import org.dromara.service.IBaseCompanyPromiseService;

import java.util.Objects;
import java.util.stream.Collectors;
import org.dromara.mapper.BaseCompanyRecordMapper;
import org.dromara.domain.BaseCompanyRecord;
import org.dromara.common.tenant.helper.TenantHelper;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Collection;
import org.dromara.common.core.exception.ServiceException;

/**
 * 企业承诺Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class BaseCompanyPromiseServiceImpl implements IBaseCompanyPromiseService {

    private final BaseCompanyPromiseMapper baseMapper;
    private final BaseCompanyRecordMapper baseCompanyRecordMapper;

    /**
     * 查询企业承诺
     *
     * @param id 主键
     * @return 企业承诺
     */
    @Override
    public BaseCompanyPromiseVo queryById(Long id){
        BaseCompanyPromiseVo vo = baseMapper.selectVoById(id);
        fillCompanyName(vo);
        return vo;
    }

    /**
     * 分页查询企业承诺列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 企业承诺分页列表
     */
    @Override
    public TableDataInfo<BaseCompanyPromiseVo> queryPageList(BaseCompanyPromiseBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<BaseCompanyPromise> lqw = buildQueryWrapper(bo);
        Page<BaseCompanyPromiseVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        fillCompanyName(result.getRecords());
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的企业承诺列表
     *
     * @param bo 查询条件
     * @return 企业承诺列表
     */
    @Override
    public List<BaseCompanyPromiseVo> queryList(BaseCompanyPromiseBo bo) {
        LambdaQueryWrapper<BaseCompanyPromise> lqw = buildQueryWrapper(bo);
        List<BaseCompanyPromiseVo> list = baseMapper.selectVoList(lqw);
        fillCompanyName(list);
        return list;
    }

    private void fillCompanyName(BaseCompanyPromiseVo vo) {
        if (vo == null || StringUtils.isBlank(vo.getTenantId())) {
            return;
        }
        String companyName = TenantHelper.ignore(() -> {
            BaseCompanyRecord record = baseCompanyRecordMapper.selectOne(
                Wrappers.<BaseCompanyRecord>lambdaQuery()
                    .eq(BaseCompanyRecord::getTenantId, vo.getTenantId())
                    .select(BaseCompanyRecord::getCompanyName)
            );
            return record != null ? record.getCompanyName() : null;
        });
        vo.setCompanyName(companyName);
    }

    private void fillCompanyName(List<BaseCompanyPromiseVo> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        List<String> tenantIds = list.stream()
            .map(BaseCompanyPromiseVo::getTenantId)
            .filter(StringUtils::isNotBlank)
            .distinct()
            .collect(Collectors.toList());
        if (tenantIds.isEmpty()) {
            return;
        }
        Map<String, String> tenantCompanyMap = TenantHelper.ignore(() -> {
            List<BaseCompanyRecord> records = baseCompanyRecordMapper.selectList(
                Wrappers.<BaseCompanyRecord>lambdaQuery()
                    .in(BaseCompanyRecord::getTenantId, tenantIds)
                    .select(BaseCompanyRecord::getTenantId, BaseCompanyRecord::getCompanyName)
            );
            return records.stream().collect(Collectors.toMap(
                BaseCompanyRecord::getTenantId,
                BaseCompanyRecord::getCompanyName,
                (k1, k2) -> k1
            ));
        });
        list.forEach(vo -> vo.setCompanyName(tenantCompanyMap.get(vo.getTenantId())));
    }

    private LambdaQueryWrapper<BaseCompanyPromise> buildQueryWrapper(BaseCompanyPromiseBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<BaseCompanyPromise> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(BaseCompanyPromise::getId);
        lqw.eq(bo.getUnitsNum() != null, BaseCompanyPromise::getUnitsNum, bo.getUnitsNum());
        lqw.eq(bo.getRunNum() != null, BaseCompanyPromise::getRunNum, bo.getRunNum());
        lqw.eq(bo.getParkNum() != null, BaseCompanyPromise::getParkNum, bo.getParkNum());
        lqw.eq(bo.getProcessNum() != null, BaseCompanyPromise::getProcessNum, bo.getProcessNum());
        lqw.eq(bo.getDangerNum() != null, BaseCompanyPromise::getDangerNum, bo.getDangerNum());
        lqw.eq(bo.getRoadWorkNum() != null, BaseCompanyPromise::getRoadWorkNum, bo.getRoadWorkNum());
        lqw.eq(bo.getSoilWorkNum() != null, BaseCompanyPromise::getSoilWorkNum, bo.getSoilWorkNum());
        lqw.eq(bo.getHighWorkNum() != null, BaseCompanyPromise::getHighWorkNum, bo.getHighWorkNum());
        lqw.eq(bo.getElectricityWorkNum() != null, BaseCompanyPromise::getElectricityWorkNum, bo.getElectricityWorkNum());
        lqw.eq(bo.getLiftingWorkNum() != null, BaseCompanyPromise::getLiftingWorkNum, bo.getLiftingWorkNum());
        lqw.eq(bo.getBlindplateWorkNum() != null, BaseCompanyPromise::getBlindplateWorkNum, bo.getBlindplateWorkNum());
        lqw.eq(bo.getFiresWorkNum() != null, BaseCompanyPromise::getFiresWorkNum, bo.getFiresWorkNum());
        lqw.eq(bo.getFire2WorkNum() != null, BaseCompanyPromise::getFire2WorkNum, bo.getFire2WorkNum());
        lqw.eq(bo.getFire1WorkNum() != null, BaseCompanyPromise::getFire1WorkNum, bo.getFire1WorkNum());
        lqw.eq(bo.getSpaceWorkNum() != null, BaseCompanyPromise::getSpaceWorkNum, bo.getSpaceWorkNum());
        lqw.eq(bo.getInspectionWorkNum() != null, BaseCompanyPromise::getInspectionWorkNum, bo.getInspectionWorkNum());
        lqw.eq(bo.getContractor() != null, BaseCompanyPromise::getContractor, bo.getContractor());
        lqw.eq(bo.getOpenParking() != null, BaseCompanyPromise::getOpenParking, bo.getOpenParking());
        lqw.eq(bo.getOpenParkingNum() != null, BaseCompanyPromise::getOpenParkingNum, bo.getOpenParkingNum());
        lqw.eq(bo.getTrialProduction() != null, BaseCompanyPromise::getTrialProduction, bo.getTrialProduction());
        lqw.eq(bo.getHasHazards() != null, BaseCompanyPromise::getHasHazards, bo.getHasHazards());
        lqw.eq(bo.getHazardRank1() != null, BaseCompanyPromise::getHazardRank1, bo.getHazardRank1());
        lqw.eq(bo.getHazardRank2() != null, BaseCompanyPromise::getHazardRank2, bo.getHazardRank2());
        lqw.eq(bo.getHazardRank3() != null, BaseCompanyPromise::getHazardRank3, bo.getHazardRank3());
        lqw.eq(bo.getHazardRank4() != null, BaseCompanyPromise::getHazardRank4, bo.getHazardRank4());
        lqw.eq(bo.getHazardRank5() != null, BaseCompanyPromise::getHazardRank5, bo.getHazardRank5());
        lqw.eq(bo.getIsLaunch() != null, BaseCompanyPromise::getIsLaunch, bo.getIsLaunch());
        lqw.eq(bo.getRiskGrade() != null, BaseCompanyPromise::getRiskGrade, bo.getRiskGrade());
        lqw.eq(bo.getCreateDate() != null, BaseCompanyPromise::getCreateDate, bo.getCreateDate());
        lqw.eq(bo.getPromiseTime() != null, BaseCompanyPromise::getPromiseTime, bo.getPromiseTime());
        lqw.between(bo.getPromiseTimeStart() != null, BaseCompanyPromise::getPromiseTime, bo.getPromiseTimeStart(), bo.getPromiseTimeEnd());
        lqw.eq(StringUtils.isNotBlank(bo.getCommitment()), BaseCompanyPromise::getCommitment, bo.getCommitment());
        lqw.like(StringUtils.isNotBlank(bo.getPromiseNotice()), BaseCompanyPromise::getPromiseNotice, bo.getPromiseNotice());
        lqw.eq(bo.getStatus() != null, BaseCompanyPromise::getStatus, bo.getStatus());
        lqw.eq(bo.getBackflowNum() != null, BaseCompanyPromise::getBackflowNum, bo.getBackflowNum());
        lqw.eq(bo.getCleanupNum() != null, BaseCompanyPromise::getCleanupNum, bo.getCleanupNum());
        lqw.eq(bo.getCutWaterNum() != null, BaseCompanyPromise::getCutWaterNum, bo.getCutWaterNum());
        lqw.eq(bo.getChangeNum() != null, BaseCompanyPromise::getChangeNum, bo.getChangeNum());
        lqw.eq(bo.getTrialProductionNum() != null, BaseCompanyPromise::getTrialProductionNum, bo.getTrialProductionNum());
        lqw.eq(bo.getContractorNum() != null, BaseCompanyPromise::getContractorNum, bo.getContractorNum());
        lqw.eq(StringUtils.isNotBlank(bo.getLeader()), BaseCompanyPromise::getLeader, bo.getLeader());
        lqw.eq(StringUtils.isNotBlank(bo.getLeaderPhone()), BaseCompanyPromise::getLeaderPhone, bo.getLeaderPhone());
        lqw.eq(bo.getWorkNumber() != null, BaseCompanyPromise::getWorkNumber, bo.getWorkNumber());
        lqw.eq(bo.getNotWorkNumber() != null, BaseCompanyPromise::getNotWorkNumber, bo.getNotWorkNumber());
        lqw.eq(bo.getOverhaulNumber() != null, BaseCompanyPromise::getOverhaulNumber, bo.getOverhaulNumber());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), BaseCompanyPromise::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增企业承诺
     *
     * @param bo 企业承诺
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(BaseCompanyPromiseBo bo) {
        BaseCompanyPromise add = MapstructUtils.convert(bo, BaseCompanyPromise.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改企业承诺
     *
     * @param bo 企业承诺
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(BaseCompanyPromiseBo bo) {
        BaseCompanyPromise update = MapstructUtils.convert(bo, BaseCompanyPromise.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(BaseCompanyPromise entity){
        //TODO 做一些数据校验,如唯一约束
        entity.setPromiseTime(new Date());

        Date createDate = entity.getCreateDate();
        if (createDate == null) {
            createDate = new Date();
            entity.setCreateDate(createDate);
        }
        
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.setTime(createDate);
        calendar.set(java.util.Calendar.HOUR_OF_DAY, 0);
        calendar.set(java.util.Calendar.MINUTE, 0);
        calendar.set(java.util.Calendar.SECOND, 0);
        calendar.set(java.util.Calendar.MILLISECOND, 0);
        Date dayStart = calendar.getTime();

        calendar.set(java.util.Calendar.HOUR_OF_DAY, 23);
        calendar.set(java.util.Calendar.MINUTE, 59);
        calendar.set(java.util.Calendar.SECOND, 59);
        calendar.set(java.util.Calendar.MILLISECOND, 999);
        Date dayEnd = calendar.getTime();

        boolean exist = baseMapper.exists(Wrappers.<BaseCompanyPromise>lambdaQuery()
            .between(BaseCompanyPromise::getCreateDate, dayStart, dayEnd)
            .ne(entity.getId() != null, BaseCompanyPromise::getId, entity.getId())
        );
        if (exist) {
            throw new ServiceException("当前租户在同一承诺日期已存在承诺记录，请勿重复承诺");
        }
    }

    /**
     * 校验并批量删除企业承诺信息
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
