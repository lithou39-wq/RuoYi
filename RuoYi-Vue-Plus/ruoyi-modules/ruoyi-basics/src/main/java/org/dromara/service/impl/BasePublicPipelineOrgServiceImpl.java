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
import org.dromara.domain.bo.BasePublicPipelineOrgBo;
import org.dromara.domain.vo.BasePublicPipelineOrgVo;
import org.dromara.domain.BasePublicPipelineOrg;
import org.dromara.mapper.BasePublicPipelineOrgMapper;
import org.dromara.service.IBasePublicPipelineOrgService;

import cn.hutool.core.collection.CollUtil;
import java.util.List;
import java.util.Map;
import java.util.Collection;
import java.util.stream.Collectors;

/**
 * 公共管线使用单位管理Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-28
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class BasePublicPipelineOrgServiceImpl implements IBasePublicPipelineOrgService {

    private final BasePublicPipelineOrgMapper baseMapper;
    private final org.dromara.mapper.BasePublicPipelineMapper pipelineMapper;

    /**
     * 查询公共管线使用单位管理
     *
     * @param id 主键
     * @return 公共管线使用单位管理
     */
    @Override
    public BasePublicPipelineOrgVo queryById(Long id){
        BasePublicPipelineOrgVo vo = baseMapper.selectVoById(id);
        fillExtraFields(vo);
        return vo;
    }

    /**
     * 分页查询公共管线使用单位管理列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 公共管线使用单位管理分页列表
     */
    @Override
    public TableDataInfo<BasePublicPipelineOrgVo> queryPageList(BasePublicPipelineOrgBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<BasePublicPipelineOrg> lqw = buildQueryWrapper(bo);
        Page<BasePublicPipelineOrgVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        fillExtraFields(result.getRecords());
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的公共管线使用单位管理列表
     *
     * @param bo 查询条件
     * @return 公共管线使用单位管理列表
     */
    @Override
    public List<BasePublicPipelineOrgVo> queryList(BasePublicPipelineOrgBo bo) {
        LambdaQueryWrapper<BasePublicPipelineOrg> lqw = buildQueryWrapper(bo);
        List<BasePublicPipelineOrgVo> list = baseMapper.selectVoList(lqw);
        fillExtraFields(list);
        return list;
    }

    private void fillExtraFields(BasePublicPipelineOrgVo vo) {
        if (vo != null && vo.getPipelineId() != null) {
            org.dromara.domain.vo.BasePublicPipelineVo pipelineVo = pipelineMapper.selectVoById(vo.getPipelineId());
            if (pipelineVo != null) {
                vo.setPipelineName(pipelineVo.getPipelineName());
            }
        }
    }

    private void fillExtraFields(List<BasePublicPipelineOrgVo> list) {
        if (CollUtil.isEmpty(list)) {
            return;
        }
        List<Long> pipelineIds = list.stream()
            .filter(java.util.Objects::nonNull)
            .map(BasePublicPipelineOrgVo::getPipelineId)
            .filter(java.util.Objects::nonNull)
            .distinct()
            .collect(Collectors.toList());
        if (CollUtil.isEmpty(pipelineIds)) {
            return;
        }
        List<org.dromara.domain.vo.BasePublicPipelineVo> pipelineList = pipelineMapper.selectVoByIds(pipelineIds);
        if (CollUtil.isEmpty(pipelineList)) {
            return;
        }
        Map<Long, String> pipelineNameMap = pipelineList.stream()
            .collect(Collectors.toMap(org.dromara.domain.vo.BasePublicPipelineVo::getId, org.dromara.domain.vo.BasePublicPipelineVo::getPipelineName, (key1, key2) -> key2));
        for (BasePublicPipelineOrgVo vo : list) {
            if (vo != null && vo.getPipelineId() != null) {
                vo.setPipelineName(pipelineNameMap.get(vo.getPipelineId()));
            }
        }
    }

    private LambdaQueryWrapper<BasePublicPipelineOrg> buildQueryWrapper(BasePublicPipelineOrgBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<BasePublicPipelineOrg> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(BasePublicPipelineOrg::getId);
        lqw.eq(bo.getPipelineId() != null, BasePublicPipelineOrg::getPipelineId, bo.getPipelineId());
        lqw.eq(StringUtils.isNotBlank(bo.getUseCode()), BasePublicPipelineOrg::getUseCode, bo.getUseCode());
        lqw.eq(StringUtils.isNotBlank(bo.getCompanyCode()), BasePublicPipelineOrg::getCompanyCode, bo.getCompanyCode());
        lqw.like(StringUtils.isNotBlank(bo.getCompanyName()), BasePublicPipelineOrg::getCompanyName, bo.getCompanyName());
        lqw.eq(StringUtils.isNotBlank(bo.getUseType()), BasePublicPipelineOrg::getUseType, bo.getUseType());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), BasePublicPipelineOrg::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增公共管线使用单位管理
     *
     * @param bo 公共管线使用单位管理
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(BasePublicPipelineOrgBo bo) {
        BasePublicPipelineOrg add = MapstructUtils.convert(bo, BasePublicPipelineOrg.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改公共管线使用单位管理
     *
     * @param bo 公共管线使用单位管理
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(BasePublicPipelineOrgBo bo) {
        BasePublicPipelineOrg update = MapstructUtils.convert(bo, BasePublicPipelineOrg.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(BasePublicPipelineOrg entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除公共管线使用单位管理信息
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
