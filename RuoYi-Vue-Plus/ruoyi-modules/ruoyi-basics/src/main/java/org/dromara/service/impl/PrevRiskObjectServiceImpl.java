package org.dromara.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.service.DeptService;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.domain.BaseDanger;
import org.dromara.domain.BasePersonRecord;
import org.dromara.domain.PrevRiskObject;
import org.dromara.domain.bo.PrevRiskObjectBo;
import org.dromara.domain.vo.PrevRiskObjectVo;
import org.dromara.mapper.BaseDangerMapper;
import org.dromara.mapper.BasePersonRecordMapper;
import org.dromara.mapper.PrevRiskObjectMapper;
import org.dromara.service.IPrevRiskObjectService;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 风险分析对象Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PrevRiskObjectServiceImpl implements IPrevRiskObjectService {

    private final PrevRiskObjectMapper baseMapper;
    private final BaseDangerMapper baseDangerMapper;
    private final DeptService deptService;
    private final BasePersonRecordMapper basePersonRecordMapper;

    /**
     * 查询风险分析对象
     *
     * @param id 主键
     * @return 风险分析对象
     */
    @Override
    public PrevRiskObjectVo queryById(Long id){
        PrevRiskObjectVo prevRiskObjectVo = baseMapper.selectVoById(id);
        fillExtraFields(prevRiskObjectVo);
        return prevRiskObjectVo;
    }

    /**
     * 分页查询风险分析对象列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 风险分析对象分页列表
     */
    @Override
    public TableDataInfo<PrevRiskObjectVo> queryPageList(PrevRiskObjectBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PrevRiskObject> lqw = buildQueryWrapper(bo);
        Page<PrevRiskObjectVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        fillExtraFields(result.getRecords());
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的风险分析对象列表
     *
     * @param bo 查询条件
     * @return 风险分析对象列表
     */
    @Override
    public List<PrevRiskObjectVo> queryList(PrevRiskObjectBo bo) {
        LambdaQueryWrapper<PrevRiskObject> lqw = buildQueryWrapper(bo);
        List<PrevRiskObjectVo> list = baseMapper.selectVoList(lqw);
        fillExtraFields(list);
        return list;
    }

    /**
     * 批量填充额外字段
     */
    @Override
    public void fillExtraFields(Collection<PrevRiskObjectVo> vos) {
        if (CollUtil.isEmpty(vos)) {
            return;
        }
        Set<Long> deptIds = new HashSet<>();
        Set<Long> personIds = new HashSet<>();
        Set<Long> dangerIds = new HashSet<>();

        for (PrevRiskObjectVo vo : vos) {
            if (vo.getDeptId() != null) deptIds.add(vo.getDeptId());
            if (vo.getHazardDept() != null) deptIds.add(vo.getHazardDept());
            if (vo.getHazardLiablePerson() != null) personIds.add(vo.getHazardLiablePerson());
            if (vo.getDangerId() != null) dangerIds.add(vo.getDangerId());
        }

        Map<Long, String> deptMap = deptIds.isEmpty() ? Map.of() : deptService.selectDeptNamesByIds(new ArrayList<>(deptIds));
        Map<Long, String> personMap = personIds.isEmpty() ? Map.of() :
            basePersonRecordMapper.selectList(Wrappers.lambdaQuery(BasePersonRecord.class).in(BasePersonRecord::getId, personIds))
                .stream().collect(Collectors.toMap(BasePersonRecord::getId, BasePersonRecord::getName, (k1, k2) -> k1));
        Map<Long, String> dangerMap = dangerIds.isEmpty() ? Map.of() :
            baseDangerMapper.selectList(Wrappers.lambdaQuery(BaseDanger.class).in(BaseDanger::getId, dangerIds))
                .stream().collect(Collectors.toMap(BaseDanger::getId, BaseDanger::getHazardName, (k1, k2) -> k1));

        for (PrevRiskObjectVo vo : vos) {
            vo.setDeptName(deptMap.get(vo.getDeptId()));
            vo.setHazardDeptName(deptMap.get(vo.getHazardDept()));
            vo.setHazardLiablePersonName(personMap.get(vo.getHazardLiablePerson()));
            if (vo.getDangerId() != null) vo.setHazardName(dangerMap.get(vo.getDangerId()));
        }
    }

    /**
     * 填充额外字段
     */
    @Override
    public void fillExtraFields(PrevRiskObjectVo vo) {
        if (vo != null) {
            fillExtraFields(Collections.singletonList(vo));
        }
    }

    private LambdaQueryWrapper<PrevRiskObject> buildQueryWrapper(PrevRiskObjectBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PrevRiskObject> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PrevRiskObject::getId);
        lqw.like(StringUtils.isNotBlank(bo.getRiskObjectName()), PrevRiskObject::getRiskObjectName, bo.getRiskObjectName());
        lqw.eq(bo.getIsDanger() != null, PrevRiskObject::getIsDanger, bo.getIsDanger());
        lqw.eq(bo.getDangerId() != null, PrevRiskObject::getDangerId, bo.getDangerId());
        lqw.eq(StringUtils.isNotBlank(bo.getHazardCode()), PrevRiskObject::getHazardCode, bo.getHazardCode());
        lqw.eq(bo.getHazardLiablePerson() != null, PrevRiskObject::getHazardLiablePerson, bo.getHazardLiablePerson());
        lqw.eq(bo.getHazardDept() != null, PrevRiskObject::getHazardDept, bo.getHazardDept());
        lqw.eq(bo.getRiskLevel() != null, PrevRiskObject::getRiskLevel, bo.getRiskLevel());
        lqw.eq(StringUtils.isNotBlank(bo.getGeo()), PrevRiskObject::getGeo, bo.getGeo());
        lqw.eq(bo.getDeptId() != null, PrevRiskObject::getDeptId, bo.getDeptId());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), PrevRiskObject::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增风险分析对象
     *
     * @param bo 风险分析对象
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PrevRiskObjectBo bo) {
        PrevRiskObject add = MapstructUtils.convert(bo, PrevRiskObject.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改风险分析对象
     *
     * @param bo 风险分析对象
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PrevRiskObjectBo bo) {
        PrevRiskObject update = MapstructUtils.convert(bo, PrevRiskObject.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PrevRiskObject entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除风险分析对象信息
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
