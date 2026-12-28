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
import org.dromara.domain.BaseCompanyRecord;
import org.dromara.domain.bo.BaseCompanyRecordBo;
import org.dromara.domain.vo.BaseCompanyRecordVo;
import org.dromara.mapper.BaseCompanyRecordMapper;
import org.dromara.service.IBaseCompanyRecordService;
import org.springframework.stereotype.Service;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.tenant.helper.TenantHelper;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 企业信息Service业务层处理
 *
 * @author xuxioashuo
 * @date 2026-04-10
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class BaseCompanyRecordServiceImpl implements IBaseCompanyRecordService {

    private final BaseCompanyRecordMapper baseMapper;

    /**
     * 查询企业信息
     *
     * @param id 主键
     * @return 企业信息
     */
    @Override
    public BaseCompanyRecordVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询企业信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 企业信息分页列表
     */
    @Override
    public TableDataInfo<BaseCompanyRecordVo> queryPageList(BaseCompanyRecordBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<BaseCompanyRecord> lqw = buildQueryWrapper(bo);
        Page<BaseCompanyRecordVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的企业信息列表
     *
     * @param bo 查询条件
     * @return 企业信息列表
     */
    @Override
    public List<BaseCompanyRecordVo> queryList(BaseCompanyRecordBo bo) {
        LambdaQueryWrapper<BaseCompanyRecord> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<BaseCompanyRecord> buildQueryWrapper(BaseCompanyRecordBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<BaseCompanyRecord> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(BaseCompanyRecord::getId);
        lqw.like(StringUtils.isNotBlank(bo.getCompanyName()), BaseCompanyRecord::getCompanyName, bo.getCompanyName());
        lqw.like(StringUtils.isNotBlank(bo.getCompanyShortName()), BaseCompanyRecord::getCompanyShortName, bo.getCompanyShortName());
        lqw.eq(StringUtils.isNotBlank(bo.getCompanyCode()), BaseCompanyRecord::getCompanyCode, bo.getCompanyCode());
        lqw.eq(bo.getIsInpark() != null, BaseCompanyRecord::getIsInpark, bo.getIsInpark());
        lqw.eq(StringUtils.isNotBlank(bo.getParkAme()), BaseCompanyRecord::getParkAme, bo.getParkAme());
        lqw.eq(StringUtils.isNotBlank(bo.getAreaCode()), BaseCompanyRecord::getAreaCode, bo.getAreaCode());
        lqw.eq(StringUtils.isNotBlank(bo.getProduceAddress()), BaseCompanyRecord::getProduceAddress, bo.getProduceAddress());
        lqw.eq(StringUtils.isNotBlank(bo.getRegisteredAddress()), BaseCompanyRecord::getRegisteredAddress, bo.getRegisteredAddress());
        lqw.eq(bo.getRegisterTime() != null, BaseCompanyRecord::getRegisterTime, bo.getRegisterTime());
        lqw.eq(bo.getRegisterCapital() != null, BaseCompanyRecord::getRegisterCapital, bo.getRegisterCapital());
        lqw.like(StringUtils.isNotBlank(bo.getLegalPersonName()), BaseCompanyRecord::getLegalPersonName, bo.getLegalPersonName());
        lqw.eq(StringUtils.isNotBlank(bo.getLegalPersonTel()), BaseCompanyRecord::getLegalPersonTel, bo.getLegalPersonTel());
        lqw.like(StringUtils.isNotBlank(bo.getLeaderPersonName()), BaseCompanyRecord::getLeaderPersonName, bo.getLeaderPersonName());
        lqw.eq(StringUtils.isNotBlank(bo.getLeaderPersonTel()), BaseCompanyRecord::getLeaderPersonTel, bo.getLeaderPersonTel());
        lqw.like(StringUtils.isNotBlank(bo.getSafetyResponsiblePersonName()), BaseCompanyRecord::getSafetyResponsiblePersonName, bo.getSafetyResponsiblePersonName());
        lqw.eq(StringUtils.isNotBlank(bo.getSafetyResponsiblePersonTel()), BaseCompanyRecord::getSafetyResponsiblePersonTel, bo.getSafetyResponsiblePersonTel());
        lqw.eq(StringUtils.isNotBlank(bo.getSafeDutyPhone()), BaseCompanyRecord::getSafeDutyPhone, bo.getSafeDutyPhone());
        lqw.eq(StringUtils.isNotBlank(bo.getPostalCode()), BaseCompanyRecord::getPostalCode, bo.getPostalCode());
        lqw.eq(StringUtils.isNotBlank(bo.getWebSite()), BaseCompanyRecord::getWebSite, bo.getWebSite());
        lqw.eq(bo.getCompanyScale() != null, BaseCompanyRecord::getCompanyScale, bo.getCompanyScale());
        lqw.eq(bo.getCompanyType() != null, BaseCompanyRecord::getCompanyType, bo.getCompanyType());
        lqw.eq(bo.getBusinessTwoType() != null, BaseCompanyRecord::getBusinessTwoType, bo.getBusinessTwoType());
        lqw.eq(bo.getIsImport() != null, BaseCompanyRecord::getIsImport, bo.getIsImport());
        lqw.eq(bo.getImportType() != null, BaseCompanyRecord::getImportType, bo.getImportType());
        lqw.eq(StringUtils.isNotBlank(bo.getCreditCode()), BaseCompanyRecord::getCreditCode, bo.getCreditCode());
        lqw.eq(StringUtils.isNotBlank(bo.getBusinessScope()), BaseCompanyRecord::getBusinessScope, bo.getBusinessScope());
        lqw.eq(StringUtils.isNotBlank(bo.getEconomicType()), BaseCompanyRecord::getEconomicType, bo.getEconomicType());
        lqw.eq(StringUtils.isNotBlank(bo.getIndustryCaegory()), BaseCompanyRecord::getIndustryCaegory, bo.getIndustryCaegory());
        lqw.eq(StringUtils.isNotBlank(bo.getIndustryClass()), BaseCompanyRecord::getIndustryClass, bo.getIndustryClass());
        lqw.eq(bo.getEmployeeNum() != null, BaseCompanyRecord::getEmployeeNum, bo.getEmployeeNum());
        lqw.eq(bo.getPractitionerNum() != null, BaseCompanyRecord::getPractitionerNum, bo.getPractitionerNum());
        lqw.eq(bo.getHighToxicOperatornNum() != null, BaseCompanyRecord::getHighToxicOperatornNum, bo.getHighToxicOperatornNum());
        lqw.eq(bo.getHazardousOperatorNum() != null, BaseCompanyRecord::getHazardousOperatorNum, bo.getHazardousOperatorNum());
        lqw.eq(bo.getSpecialOperaterNum() != null, BaseCompanyRecord::getSpecialOperaterNum, bo.getSpecialOperaterNum());
        lqw.eq(bo.getEnterpriseStatus() != null, BaseCompanyRecord::getEnterpriseStatus, bo.getEnterpriseStatus());
        lqw.eq(bo.getFactoryArea() != null, BaseCompanyRecord::getFactoryArea, bo.getFactoryArea());
        lqw.eq(bo.getRiskLevel() != null, BaseCompanyRecord::getRiskLevel, bo.getRiskLevel());
        lqw.eq(StringUtils.isNotBlank(bo.getGeo()), BaseCompanyRecord::getGeo, bo.getGeo());
        lqw.eq(bo.getDeptId() != null, BaseCompanyRecord::getDeptId, bo.getDeptId());
        return lqw;
    }

    /**
     * 新增企业信息
     *
     * @param bo 企业信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(BaseCompanyRecordBo bo) {
        BaseCompanyRecord add = MapstructUtils.convert(bo, BaseCompanyRecord.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改企业信息
     *
     * @param bo 企业信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(BaseCompanyRecordBo bo) {
        BaseCompanyRecord update = MapstructUtils.convert(bo, BaseCompanyRecord.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(BaseCompanyRecord entity){
        //TODO 做一些数据校验,如唯一约束
        if (entity.getId() == null) {
            boolean exist = baseMapper.exists(new LambdaQueryWrapper<BaseCompanyRecord>());
            if (exist) {
                throw new ServiceException("当前租户下已存在企业信息，一个租户只能有一个企业");
            }
        }
    }

    /**
     * 校验并批量删除企业信息信息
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

    /**
     * 根据租户ID获取企业名称
     *
     * @param tenantId 租户ID
     * @return 企业名称
     */
    @Override
    public String getCompanyNameByTenantId(String tenantId) {
        if (StringUtils.isBlank(tenantId)) {
            return null;
        }
        return TenantHelper.ignore(() -> {
            BaseCompanyRecord record = baseMapper.selectOne(new LambdaQueryWrapper<BaseCompanyRecord>()
                .select(BaseCompanyRecord::getCompanyName)
                .eq(BaseCompanyRecord::getTenantId, tenantId)
                .last("limit 1"));
            return record != null ? record.getCompanyName() : null;
        });
    }
}
