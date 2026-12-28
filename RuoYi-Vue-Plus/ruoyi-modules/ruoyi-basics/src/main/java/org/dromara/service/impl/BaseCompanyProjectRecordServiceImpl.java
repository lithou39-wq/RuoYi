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
import org.dromara.domain.bo.BaseCompanyProjectRecordBo;
import org.dromara.domain.vo.BaseCompanyProjectRecordVo;
import org.dromara.domain.BaseCompanyProjectRecord;
import org.dromara.mapper.BaseCompanyProjectRecordMapper;
import org.dromara.service.IBaseCompanyProjectRecordService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 三同时Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-12
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class BaseCompanyProjectRecordServiceImpl implements IBaseCompanyProjectRecordService {

    private final BaseCompanyProjectRecordMapper baseMapper;

    /**
     * 查询三同时
     *
     * @param id 主键
     * @return 三同时
     */
    @Override
    public BaseCompanyProjectRecordVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询三同时列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 三同时分页列表
     */
    @Override
    public TableDataInfo<BaseCompanyProjectRecordVo> queryPageList(BaseCompanyProjectRecordBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<BaseCompanyProjectRecord> lqw = buildQueryWrapper(bo);
        Page<BaseCompanyProjectRecordVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的三同时列表
     *
     * @param bo 查询条件
     * @return 三同时列表
     */
    @Override
    public List<BaseCompanyProjectRecordVo> queryList(BaseCompanyProjectRecordBo bo) {
        LambdaQueryWrapper<BaseCompanyProjectRecord> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<BaseCompanyProjectRecord> buildQueryWrapper(BaseCompanyProjectRecordBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<BaseCompanyProjectRecord> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(BaseCompanyProjectRecord::getId);
        lqw.like(StringUtils.isNotBlank(bo.getProjectName()), BaseCompanyProjectRecord::getProjectName, bo.getProjectName());
        lqw.eq(bo.getProjectType() != null, BaseCompanyProjectRecord::getProjectType, bo.getProjectType());
        lqw.eq(StringUtils.isNotBlank(bo.getDeviceCode()), BaseCompanyProjectRecord::getDeviceCode, bo.getDeviceCode());
        lqw.like(StringUtils.isNotBlank(bo.getDeviceName()), BaseCompanyProjectRecord::getDeviceName, bo.getDeviceName());
        lqw.eq(bo.getProjectTotalInvestment() != null, BaseCompanyProjectRecord::getProjectTotalInvestment, bo.getProjectTotalInvestment());
        lqw.eq(StringUtils.isNotBlank(bo.getProjectBuildAddress()), BaseCompanyProjectRecord::getProjectBuildAddress, bo.getProjectBuildAddress());
        lqw.eq(StringUtils.isNotBlank(bo.getProjectBuildUnit()), BaseCompanyProjectRecord::getProjectBuildUnit, bo.getProjectBuildUnit());
        lqw.eq(bo.getProjectBeginDate() != null, BaseCompanyProjectRecord::getProjectBeginDate, bo.getProjectBeginDate());
        lqw.eq(bo.getProjectEndDate() != null, BaseCompanyProjectRecord::getProjectEndDate, bo.getProjectEndDate());
        lqw.eq(StringUtils.isNotBlank(bo.getProjectDesc()), BaseCompanyProjectRecord::getProjectDesc, bo.getProjectDesc());
        lqw.eq(bo.getProjectStatus() != null, BaseCompanyProjectRecord::getProjectStatus, bo.getProjectStatus());
        lqw.eq(bo.getApprovalApplyDate() != null, BaseCompanyProjectRecord::getApprovalApplyDate, bo.getApprovalApplyDate());
        lqw.eq(bo.getApprovalPassDate() != null, BaseCompanyProjectRecord::getApprovalPassDate, bo.getApprovalPassDate());
        lqw.eq(StringUtils.isNotBlank(bo.getApprovlFile()), BaseCompanyProjectRecord::getApprovlFile, bo.getApprovlFile());
        lqw.eq(bo.getDesignBeginDate() != null, BaseCompanyProjectRecord::getDesignBeginDate, bo.getDesignBeginDate());
        lqw.eq(bo.getDesignEndDate() != null, BaseCompanyProjectRecord::getDesignEndDate, bo.getDesignEndDate());
        lqw.eq(StringUtils.isNotBlank(bo.getDesignFile()), BaseCompanyProjectRecord::getDesignFile, bo.getDesignFile());
        lqw.eq(bo.getBuildBeginDate() != null, BaseCompanyProjectRecord::getBuildBeginDate, bo.getBuildBeginDate());
        lqw.eq(bo.getBuildEndDate() != null, BaseCompanyProjectRecord::getBuildEndDate, bo.getBuildEndDate());
        lqw.eq(StringUtils.isNotBlank(bo.getBuildFile()), BaseCompanyProjectRecord::getBuildFile, bo.getBuildFile());
        lqw.eq(bo.getTestProductionBeginDate() != null, BaseCompanyProjectRecord::getTestProductionBeginDate, bo.getTestProductionBeginDate());
        lqw.eq(bo.getTestProductionEndDate() != null, BaseCompanyProjectRecord::getTestProductionEndDate, bo.getTestProductionEndDate());
        lqw.eq(StringUtils.isNotBlank(bo.getTestProductionFile()), BaseCompanyProjectRecord::getTestProductionFile, bo.getTestProductionFile());
        lqw.eq(bo.getAcceptanceBeginDate() != null, BaseCompanyProjectRecord::getAcceptanceBeginDate, bo.getAcceptanceBeginDate());
        lqw.eq(bo.getAcceptanceEndDate() != null, BaseCompanyProjectRecord::getAcceptanceEndDate, bo.getAcceptanceEndDate());
        lqw.eq(StringUtils.isNotBlank(bo.getAcceptanceFile()), BaseCompanyProjectRecord::getAcceptanceFile, bo.getAcceptanceFile());
        lqw.eq(bo.getApprovalStatus() != null, BaseCompanyProjectRecord::getApprovalStatus, bo.getApprovalStatus());
        lqw.eq(bo.getDesignStatus() != null, BaseCompanyProjectRecord::getDesignStatus, bo.getDesignStatus());
        lqw.eq(bo.getBuildStatus() != null, BaseCompanyProjectRecord::getBuildStatus, bo.getBuildStatus());
        lqw.eq(bo.getTestProductionStatus() != null, BaseCompanyProjectRecord::getTestProductionStatus, bo.getTestProductionStatus());
        lqw.eq(bo.getAcceptanceStatus() != null, BaseCompanyProjectRecord::getAcceptanceStatus, bo.getAcceptanceStatus());
        lqw.eq(bo.getDeptId() != null, BaseCompanyProjectRecord::getDeptId, bo.getDeptId());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), BaseCompanyProjectRecord::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增三同时
     *
     * @param bo 三同时
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(BaseCompanyProjectRecordBo bo) {
        BaseCompanyProjectRecord add = MapstructUtils.convert(bo, BaseCompanyProjectRecord.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改三同时
     *
     * @param bo 三同时
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(BaseCompanyProjectRecordBo bo) {
        BaseCompanyProjectRecord update = MapstructUtils.convert(bo, BaseCompanyProjectRecord.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(BaseCompanyProjectRecord entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除三同时信息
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
