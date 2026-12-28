package org.dromara.service.impl;

import org.dromara.common.core.service.DeptService;
import org.dromara.common.core.service.PostService;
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
import org.dromara.domain.bo.BasePersonRecordBo;
import org.dromara.domain.vo.BasePersonRecordVo;
import org.dromara.domain.BasePersonRecord;
import org.dromara.mapper.BasePersonRecordMapper;
import org.dromara.service.IBasePersonRecordService;

import java.util.*;
import java.util.Collection;

/**
 * 人员基础信息Service业务层处理
 *
 * @author xuxioashuo
 * @date 2026-04-12
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class BasePersonRecordServiceImpl implements IBasePersonRecordService {

    private final BasePersonRecordMapper baseMapper;
    private final DeptService deptService;
    private final PostService postService;
    /**
     * 查询人员基础信息
     *
     * @param id 主键
     * @return 人员基础信息
     */
    @Override
    public BasePersonRecordVo queryById(Long id){
        BasePersonRecordVo basePersonRecordVo = baseMapper.selectVoById(id);
        fillExtraFields(basePersonRecordVo);
        return basePersonRecordVo;
    }

    /**
     * 分页查询人员基础信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 人员基础信息分页列表
     */
    @Override
    public TableDataInfo<BasePersonRecordVo> queryPageList(BasePersonRecordBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<BasePersonRecord> lqw = buildQueryWrapper(bo);
        Page<BasePersonRecordVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        fillExtraFields(result.getRecords());
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的人员基础信息列表
     *
     * @param bo 查询条件
     * @return 人员基础信息列表
     */
    @Override
    public List<BasePersonRecordVo> queryList(BasePersonRecordBo bo) {
        LambdaQueryWrapper<BasePersonRecord> lqw = buildQueryWrapper(bo);
        List<BasePersonRecordVo> list = baseMapper.selectVoList(lqw);
        fillExtraFields(list);
        return list;
    }

    /**
     * 批量填充额外字段
     */
    @Override
    public void fillExtraFields(Collection<BasePersonRecordVo> vos) {
        if (cn.hutool.core.collection.CollUtil.isEmpty(vos)) {
            return;
        }
        Set<Long> deptIds = new HashSet<>();
        Set<Long> postIds = new HashSet<>();
        for (BasePersonRecordVo vo : vos) {
            if (vo.getDeptId() != null) deptIds.add(vo.getDeptId());
            if (vo.getPositionId() != null) postIds.add(vo.getPositionId());
        }

        Map<Long, String> deptMap = deptIds.isEmpty() ? Map.of() : deptService.selectDeptNamesByIds(new ArrayList<>(deptIds));
        Map<Long, String> postMap = postIds.isEmpty() ? Map.of() : postService.selectPostNamesByIds(new ArrayList<>(postIds));

        for (BasePersonRecordVo vo : vos) {
            vo.setDeptName(deptMap.get(vo.getDeptId()));
            vo.setPositionName(postMap.get(vo.getPositionId()));
        }
    }

    /**
     * 填充额外字段
     */
    @Override
    public void fillExtraFields(BasePersonRecordVo vo) {
        if (vo == null) {
            return;
        }
        fillExtraFields(Collections.singletonList(vo));
    }

    private LambdaQueryWrapper<BasePersonRecord> buildQueryWrapper(BasePersonRecordBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<BasePersonRecord> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(BasePersonRecord::getId);
        lqw.like(StringUtils.isNotBlank(bo.getName()), BasePersonRecord::getName, bo.getName());
        lqw.eq(StringUtils.isNotBlank(bo.getJobCode()), BasePersonRecord::getJobCode, bo.getJobCode());
        lqw.eq(bo.getPersonType() != null, BasePersonRecord::getPersonType, bo.getPersonType());
        lqw.eq(bo.getBirthDate() != null, BasePersonRecord::getBirthDate, bo.getBirthDate());
        lqw.eq(bo.getIdType() != null, BasePersonRecord::getIdType, bo.getIdType());
        lqw.eq(StringUtils.isNotBlank(bo.getIdCard()), BasePersonRecord::getIdCard, bo.getIdCard());
        lqw.eq(StringUtils.isNotBlank(bo.getMobile()), BasePersonRecord::getMobile, bo.getMobile());
        lqw.eq(bo.getGender() != null, BasePersonRecord::getGender, bo.getGender());
        lqw.eq(bo.getPositionId() != null, BasePersonRecord::getPositionId, bo.getPositionId());
        lqw.eq(StringUtils.isNotBlank(bo.getLastGradCollege()), BasePersonRecord::getLastGradCollege, bo.getLastGradCollege());
        lqw.eq(bo.getEducation() != null, BasePersonRecord::getEducation, bo.getEducation());
        lqw.eq(bo.getMajorType() != null, BasePersonRecord::getMajorType, bo.getMajorType());
        lqw.like(StringUtils.isNotBlank(bo.getMajorName()), BasePersonRecord::getMajorName, bo.getMajorName());
        lqw.eq(StringUtils.isNotBlank(bo.getDuties()), BasePersonRecord::getDuties, bo.getDuties());
        lqw.eq(bo.getEntryDate() != null, BasePersonRecord::getEntryDate, bo.getEntryDate());
        lqw.eq(bo.getChemicalDiploma() != null, BasePersonRecord::getChemicalDiploma, bo.getChemicalDiploma());
        lqw.eq(bo.getIsSafetyProduceManagePeople() != null, BasePersonRecord::getIsSafetyProduceManagePeople, bo.getIsSafetyProduceManagePeople());
        lqw.eq(bo.getIsSecurityBuilderPeople() != null, BasePersonRecord::getIsSecurityBuilderPeople, bo.getIsSecurityBuilderPeople());
        lqw.eq(bo.getIsRegisterSecurityPeople() != null, BasePersonRecord::getIsRegisterSecurityPeople, bo.getIsRegisterSecurityPeople());
        lqw.eq(bo.getSecurityQualicationType() != null, BasePersonRecord::getSecurityQualicationType, bo.getSecurityQualicationType());
        lqw.like(StringUtils.isNotBlank(bo.getSecurityCertiName()), BasePersonRecord::getSecurityCertiName, bo.getSecurityCertiName());
        lqw.eq(StringUtils.isNotBlank(bo.getSecurityCertiNum()), BasePersonRecord::getSecurityCertiNum, bo.getSecurityCertiNum());
        lqw.eq(bo.getSecurityFirstIssuDate() != null, BasePersonRecord::getSecurityFirstIssuDate, bo.getSecurityFirstIssuDate());
        lqw.eq(bo.getSecurityEffStime() != null, BasePersonRecord::getSecurityEffStime, bo.getSecurityEffStime());
        lqw.eq(bo.getSecurityEffEtime() != null, BasePersonRecord::getSecurityEffEtime, bo.getSecurityEffEtime());
        lqw.eq(bo.getStatus() != null, BasePersonRecord::getStatus, bo.getStatus());
        lqw.eq(bo.getDeptId() != null, BasePersonRecord::getDeptId, bo.getDeptId());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), BasePersonRecord::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增人员基础信息
     *
     * @param bo 人员基础信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(BasePersonRecordBo bo) {
        BasePersonRecord add = MapstructUtils.convert(bo, BasePersonRecord.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改人员基础信息
     *
     * @param bo 人员基础信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(BasePersonRecordBo bo) {
        BasePersonRecord update = MapstructUtils.convert(bo, BasePersonRecord.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(BasePersonRecord entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除人员基础信息信息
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
