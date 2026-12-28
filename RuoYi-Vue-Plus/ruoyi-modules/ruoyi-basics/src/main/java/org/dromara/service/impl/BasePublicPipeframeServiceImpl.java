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
import org.dromara.domain.bo.BasePublicPipeframeBo;
import org.dromara.domain.vo.BasePublicPipeframeVo;
import org.dromara.domain.BasePublicPipeframe;
import org.dromara.mapper.BasePublicPipeframeMapper;
import org.dromara.service.IBasePublicPipeframeService;

import cn.hutool.core.collection.CollUtil;
import java.util.List;
import java.util.Map;
import java.util.Collection;
import java.util.stream.Collectors;

/**
 * 公共管架基础信息Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-28
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class BasePublicPipeframeServiceImpl implements IBasePublicPipeframeService {

    private final BasePublicPipeframeMapper baseMapper;
    private final org.dromara.mapper.BasePublicPipeMapper pipeMapper;

    /**
     * 查询公共管架基础信息
     *
     * @param id 主键
     * @return 公共管架基础信息
     */
    @Override
    public BasePublicPipeframeVo queryById(Long id){
        BasePublicPipeframeVo vo = baseMapper.selectVoById(id);
        fillExtraFields(vo);
        return vo;
    }

    /**
     * 分页查询公共管架基础信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 公共管架基础信息分页列表
     */
    @Override
    public TableDataInfo<BasePublicPipeframeVo> queryPageList(BasePublicPipeframeBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<BasePublicPipeframe> lqw = buildQueryWrapper(bo);
        Page<BasePublicPipeframeVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        fillExtraFields(result.getRecords());
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的公共管架基础信息列表
     *
     * @param bo 查询条件
     * @return 公共管架基础信息列表
     */
    @Override
    public List<BasePublicPipeframeVo> queryList(BasePublicPipeframeBo bo) {
        LambdaQueryWrapper<BasePublicPipeframe> lqw = buildQueryWrapper(bo);
        List<BasePublicPipeframeVo> list = baseMapper.selectVoList(lqw);
        fillExtraFields(list);
        return list;
    }

    private void fillExtraFields(BasePublicPipeframeVo vo) {
        if (vo != null && vo.getPipeId() != null) {
            org.dromara.domain.vo.BasePublicPipeVo pipeVo = pipeMapper.selectVoById(vo.getPipeId());
            if (pipeVo != null) {
                vo.setPipeName(pipeVo.getPipeName());
            }
        }
    }

    private void fillExtraFields(List<BasePublicPipeframeVo> list) {
        if (CollUtil.isEmpty(list)) {
            return;
        }
        List<Long> pipeIds = list.stream()
            .filter(java.util.Objects::nonNull)
            .map(BasePublicPipeframeVo::getPipeId)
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
        for (BasePublicPipeframeVo vo : list) {
            if (vo != null && vo.getPipeId() != null) {
                vo.setPipeName(pipeNameMap.get(vo.getPipeId()));
            }
        }
    }

    private LambdaQueryWrapper<BasePublicPipeframe> buildQueryWrapper(BasePublicPipeframeBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<BasePublicPipeframe> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(BasePublicPipeframe::getId);
        lqw.eq(bo.getPipeId() != null, BasePublicPipeframe::getPipeId, bo.getPipeId());
        lqw.eq(StringUtils.isNotBlank(bo.getPipeframeCode()), BasePublicPipeframe::getPipeframeCode, bo.getPipeframeCode());
        lqw.like(StringUtils.isNotBlank(bo.getPipeframeName()), BasePublicPipeframe::getPipeframeName, bo.getPipeframeName());
        lqw.eq(bo.getPipeframeType() != null, BasePublicPipeframe::getPipeframeType, bo.getPipeframeType());
        lqw.eq(bo.getPipeframeUdate() != null, BasePublicPipeframe::getPipeframeUdate, bo.getPipeframeUdate());
        lqw.eq(bo.getPipeState() != null, BasePublicPipeframe::getPipeState, bo.getPipeState());
        lqw.eq(StringUtils.isNotBlank(bo.getPipeRemarks()), BasePublicPipeframe::getPipeRemarks, bo.getPipeRemarks());
        lqw.eq(StringUtils.isNotBlank(bo.getPipeInfomation()), BasePublicPipeframe::getPipeInfomation, bo.getPipeInfomation());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), BasePublicPipeframe::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增公共管架基础信息
     *
     * @param bo 公共管架基础信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(BasePublicPipeframeBo bo) {
        BasePublicPipeframe add = MapstructUtils.convert(bo, BasePublicPipeframe.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改公共管架基础信息
     *
     * @param bo 公共管架基础信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(BasePublicPipeframeBo bo) {
        BasePublicPipeframe update = MapstructUtils.convert(bo, BasePublicPipeframe.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(BasePublicPipeframe entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除公共管架基础信息信息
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
