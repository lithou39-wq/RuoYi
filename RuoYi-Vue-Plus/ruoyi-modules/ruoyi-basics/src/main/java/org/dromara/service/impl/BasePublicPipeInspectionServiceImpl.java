package org.dromara.service.impl;import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.dromara.domain.bo.BasePublicPipeInspectionBo;
import org.dromara.domain.vo.BasePublicPipeInspectionVo;
import org.dromara.domain.BasePublicPipeInspection;
import org.dromara.mapper.BasePublicPipeInspectionMapper;
import org.dromara.service.IBasePublicPipeInspectionService;

import cn.hutool.core.collection.CollUtil;
import java.util.List;
import java.util.Map;
import java.util.Collection;
import java.util.stream.Collectors;

/**
 * 公共管廊巡检记录Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-28
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class BasePublicPipeInspectionServiceImpl implements IBasePublicPipeInspectionService {

    private final BasePublicPipeInspectionMapper baseMapper;
    private final org.dromara.mapper.BasePublicPipeMapper pipeMapper;

    /**
     * 查询公共管廊巡检记录
     *
     * @param id 主键
     * @return 公共管廊巡检记录
     */
    @Override
    public BasePublicPipeInspectionVo queryById(Long id){
        BasePublicPipeInspectionVo vo = baseMapper.selectVoById(id);
        fillExtraFields(vo);
        return vo;
    }

    /**
     * 分页查询公共管廊巡检记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 公共管廊巡检记录分页列表
     */
    @Override
    public TableDataInfo<BasePublicPipeInspectionVo> queryPageList(BasePublicPipeInspectionBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<BasePublicPipeInspection> lqw = buildQueryWrapper(bo);
        Page<BasePublicPipeInspectionVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        fillExtraFields(result.getRecords());
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的公共管廊巡检记录列表
     *
     * @param bo 查询条件
     * @return 公共管廊巡检记录列表
     */
    @Override
    public List<BasePublicPipeInspectionVo> queryList(BasePublicPipeInspectionBo bo) {
        LambdaQueryWrapper<BasePublicPipeInspection> lqw = buildQueryWrapper(bo);
        List<BasePublicPipeInspectionVo> list = baseMapper.selectVoList(lqw);
        fillExtraFields(list);
        return list;
    }

    private void fillExtraFields(BasePublicPipeInspectionVo vo) {
        if (vo != null && vo.getPipeId() != null) {
            org.dromara.domain.vo.BasePublicPipeVo pipeVo = pipeMapper.selectVoById(vo.getPipeId());
            if (pipeVo != null) {
                vo.setPipeName(pipeVo.getPipeName());
            }
        }
    }

    private void fillExtraFields(List<BasePublicPipeInspectionVo> list) {
        if (CollUtil.isEmpty(list)) {
            return;
        }
        List<Long> pipeIds = list.stream()
            .filter(java.util.Objects::nonNull)
            .map(BasePublicPipeInspectionVo::getPipeId)
            .filter(java.util.Objects::nonNull)
            .distinct()
            .collect(Collectors.toList());
        if (CollUtil.isEmpty(pipeIds)) {
            return;
        }
        List<org.dromara.domain.vo.BasePublicPipeVo> pipeList = pipeMapper.selectVoByIds(pipeIds);
        if (CollUtil.isEmpty(pipeList)) {
            return;
        }
        Map<Long, String> pipeNameMap = pipeList.stream()
            .collect(Collectors.toMap(org.dromara.domain.vo.BasePublicPipeVo::getId, org.dromara.domain.vo.BasePublicPipeVo::getPipeName, (key1, key2) -> key2));
        for (BasePublicPipeInspectionVo vo : list) {
            if (vo != null && vo.getPipeId() != null) {
                vo.setPipeName(pipeNameMap.get(vo.getPipeId()));
            }
        }
    }

    private LambdaQueryWrapper<BasePublicPipeInspection> buildQueryWrapper(BasePublicPipeInspectionBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<BasePublicPipeInspection> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(BasePublicPipeInspection::getId);
        lqw.eq(bo.getPipeId() != null, BasePublicPipeInspection::getPipeId, bo.getPipeId());
        lqw.eq(bo.getInspectionStartTime() != null, BasePublicPipeInspection::getInspectionStartTime, bo.getInspectionStartTime());
        lqw.eq(bo.getInspectionEndTime() != null, BasePublicPipeInspection::getInspectionEndTime, bo.getInspectionEndTime());
        lqw.eq(StringUtils.isNotBlank(bo.getInspectionPerson()), BasePublicPipeInspection::getInspectionPerson, bo.getInspectionPerson());
        lqw.eq(StringUtils.isNotBlank(bo.getInspectionOrg()), BasePublicPipeInspection::getInspectionOrg, bo.getInspectionOrg());
        lqw.eq(StringUtils.isNotBlank(bo.getInspectionResult()), BasePublicPipeInspection::getInspectionResult, bo.getInspectionResult());
        lqw.eq(StringUtils.isNotBlank(bo.getInspectionRecord()), BasePublicPipeInspection::getInspectionRecord, bo.getInspectionRecord());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), BasePublicPipeInspection::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增公共管廊巡检记录
     *
     * @param bo 公共管廊巡检记录
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(BasePublicPipeInspectionBo bo) {
        BasePublicPipeInspection add = MapstructUtils.convert(bo, BasePublicPipeInspection.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改公共管廊巡检记录
     *
     * @param bo 公共管廊巡检记录
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(BasePublicPipeInspectionBo bo) {
        BasePublicPipeInspection update = MapstructUtils.convert(bo, BasePublicPipeInspection.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(BasePublicPipeInspection entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除公共管廊巡检记录信息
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
