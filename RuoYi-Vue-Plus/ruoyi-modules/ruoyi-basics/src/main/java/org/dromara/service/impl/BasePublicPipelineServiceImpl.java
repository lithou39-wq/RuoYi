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
import org.dromara.domain.bo.BasePublicPipelineBo;
import org.dromara.domain.vo.BasePublicPipelineVo;
import org.dromara.domain.BasePublicPipeline;
import org.dromara.mapper.BasePublicPipelineMapper;
import org.dromara.service.IBasePublicPipelineService;

import cn.hutool.core.collection.CollUtil;
import java.util.List;
import java.util.Map;
import java.util.Collection;
import java.util.stream.Collectors;

/**
 * 公共管线基础信息Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-28
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class BasePublicPipelineServiceImpl implements IBasePublicPipelineService {

    private final BasePublicPipelineMapper baseMapper;
    private final org.dromara.mapper.BasePublicPipeMapper pipeMapper;
    private final org.dromara.mapper.EmeEmeSdsMapper emeEmeSdsMapper;

    /**
     * 查询公共管线基础信息
     *
     * @param id 主键
     * @return 公共管线基础信息
     */
    @Override
    public BasePublicPipelineVo queryById(Long id){
        BasePublicPipelineVo vo = baseMapper.selectVoById(id);
        fillExtraFields(vo);
        return vo;
    }

    /**
     * 分页查询公共管线基础信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 公共管线基础信息分页列表
     */
    @Override
    public TableDataInfo<BasePublicPipelineVo> queryPageList(BasePublicPipelineBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<BasePublicPipeline> lqw = buildQueryWrapper(bo);
        Page<BasePublicPipelineVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        fillExtraFields(result.getRecords());
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的公共管线基础信息列表
     *
     * @param bo 查询条件
     * @return 公共管线基础信息列表
     */
    @Override
    public List<BasePublicPipelineVo> queryList(BasePublicPipelineBo bo) {
        LambdaQueryWrapper<BasePublicPipeline> lqw = buildQueryWrapper(bo);
        List<BasePublicPipelineVo> list = baseMapper.selectVoList(lqw);
        fillExtraFields(list);
        return list;
    }

    private void fillExtraFields(BasePublicPipelineVo vo) {
        if (vo != null) {
            if (vo.getPipeId() != null) {
                org.dromara.domain.vo.BasePublicPipeVo pipeVo = pipeMapper.selectVoById(vo.getPipeId());
                if (pipeVo != null) {
                    vo.setPipeName(pipeVo.getPipeName());
                }
            }
            if (StringUtils.isNotBlank(vo.getSdsIds())) {
                List<Long> ids = java.util.Arrays.stream(vo.getSdsIds().split(","))
                    .filter(StringUtils::isNotBlank)
                    .map(String::trim)
                    .map(Long::parseLong)
                    .collect(Collectors.toList());
                if (CollUtil.isNotEmpty(ids)) {
                    List<org.dromara.domain.vo.EmeEmeSdsVo> sdsList = emeEmeSdsMapper.selectVoByIds(ids);
                    if (CollUtil.isNotEmpty(sdsList)) {
                        String sdsNames = sdsList.stream().map(org.dromara.domain.vo.EmeEmeSdsVo::getSdsName).collect(Collectors.joining(","));
                        vo.setSdsNames(sdsNames);
                    }
                }
            }
        }
    }

    private void fillExtraFields(List<BasePublicPipelineVo> list) {
        if (CollUtil.isEmpty(list)) {
            return;
        }
        List<Long> pipeIds = list.stream()
            .filter(java.util.Objects::nonNull)
            .map(BasePublicPipelineVo::getPipeId)
            .filter(java.util.Objects::nonNull)
            .distinct()
            .collect(Collectors.toList());
        if (CollUtil.isNotEmpty(pipeIds)) {
            List<org.dromara.domain.vo.BasePublicPipeVo> pipeList = pipeMapper.selectVoByIds(pipeIds);
            if (CollUtil.isNotEmpty(pipeList)) {
                Map<Long, String> pipeNameMap = pipeList.stream()
                    .collect(Collectors.toMap(org.dromara.domain.vo.BasePublicPipeVo::getId, org.dromara.domain.vo.BasePublicPipeVo::getPipeName, (key1, key2) -> key2));
                for (BasePublicPipelineVo vo : list) {
                    if (vo != null && vo.getPipeId() != null) {
                        vo.setPipeName(pipeNameMap.get(vo.getPipeId()));
                    }
                }
            }
        }

        List<Long> sdsIdsAll = new java.util.ArrayList<>();
        for (BasePublicPipelineVo vo : list) {
            if (vo != null && StringUtils.isNotBlank(vo.getSdsIds())) {
                List<Long> ids = java.util.Arrays.stream(vo.getSdsIds().split(","))
                    .filter(StringUtils::isNotBlank)
                    .map(String::trim)
                    .map(Long::parseLong)
                    .collect(Collectors.toList());
                sdsIdsAll.addAll(ids);
            }
        }
        sdsIdsAll = sdsIdsAll.stream().distinct().collect(Collectors.toList());

        if (CollUtil.isNotEmpty(sdsIdsAll)) {
            List<org.dromara.domain.vo.EmeEmeSdsVo> sdsList = emeEmeSdsMapper.selectVoByIds(sdsIdsAll);
            if (CollUtil.isNotEmpty(sdsList)) {
                Map<Long, String> sdsNameMap = sdsList.stream()
                    .collect(Collectors.toMap(org.dromara.domain.vo.EmeEmeSdsVo::getId, org.dromara.domain.vo.EmeEmeSdsVo::getSdsName, (key1, key2) -> key2));
                for (BasePublicPipelineVo vo : list) {
                    if (vo != null && StringUtils.isNotBlank(vo.getSdsIds())) {
                        List<Long> ids = java.util.Arrays.stream(vo.getSdsIds().split(","))
                            .filter(StringUtils::isNotBlank)
                            .map(String::trim)
                            .map(Long::parseLong)
                            .collect(Collectors.toList());
                        List<String> names = new java.util.ArrayList<>();
                        for (Long id : ids) {
                            if (sdsNameMap.containsKey(id)) {
                                names.add(sdsNameMap.get(id));
                            }
                        }
                        if (CollUtil.isNotEmpty(names)) {
                            vo.setSdsNames(String.join(",", names));
                        }
                    }
                }
            }
        }
    }

    private LambdaQueryWrapper<BasePublicPipeline> buildQueryWrapper(BasePublicPipelineBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<BasePublicPipeline> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(BasePublicPipeline::getId);
        lqw.eq(bo.getPipeId() != null, BasePublicPipeline::getPipeId, bo.getPipeId());
        lqw.eq(StringUtils.isNotBlank(bo.getPipelineCode()), BasePublicPipeline::getPipelineCode, bo.getPipelineCode());
        lqw.like(StringUtils.isNotBlank(bo.getPipelineName()), BasePublicPipeline::getPipelineName, bo.getPipelineName());
        lqw.eq(bo.getPipelineCs() != null, BasePublicPipeline::getPipelineCs, bo.getPipelineCs());
        lqw.eq(StringUtils.isNotBlank(bo.getPipelinePosition()), BasePublicPipeline::getPipelinePosition, bo.getPipelinePosition());
        lqw.like(StringUtils.isNotBlank(bo.getSdsIds()), BasePublicPipeline::getSdsIds, bo.getSdsIds());
        lqw.like(StringUtils.isNotBlank(bo.getPipelineMedianame()), BasePublicPipeline::getPipelineMedianame, bo.getPipelineMedianame());
        lqw.eq(bo.getPipeState() != null, BasePublicPipeline::getPipeState, bo.getPipeState());
        lqw.eq(StringUtils.isNotBlank(bo.getPipeRemarks()), BasePublicPipeline::getPipeRemarks, bo.getPipeRemarks());
        lqw.eq(StringUtils.isNotBlank(bo.getPipeInfomation()), BasePublicPipeline::getPipeInfomation, bo.getPipeInfomation());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), BasePublicPipeline::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增公共管线基础信息
     *
     * @param bo 公共管线基础信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(BasePublicPipelineBo bo) {
        BasePublicPipeline add = MapstructUtils.convert(bo, BasePublicPipeline.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改公共管线基础信息
     *
     * @param bo 公共管线基础信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(BasePublicPipelineBo bo) {
        BasePublicPipeline update = MapstructUtils.convert(bo, BasePublicPipeline.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(BasePublicPipeline entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除公共管线基础信息信息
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
