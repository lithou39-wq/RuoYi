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
import org.dromara.domain.bo.EmeEmeStandardPolicyBo;
import org.dromara.domain.vo.EmeEmeStandardPolicyVo;
import org.dromara.domain.EmeEmeStandardPolicy;
import org.dromara.mapper.EmeEmeStandardPolicyMapper;
import org.dromara.service.IEmeEmeStandardPolicyService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 政策文件Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-26
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class EmeEmeStandardPolicyServiceImpl implements IEmeEmeStandardPolicyService {

    private final EmeEmeStandardPolicyMapper baseMapper;

    /**
     * 查询政策文件
     *
     * @param id 主键
     * @return 政策文件
     */
    @Override
    public EmeEmeStandardPolicyVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询政策文件列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 政策文件分页列表
     */
    @Override
    public TableDataInfo<EmeEmeStandardPolicyVo> queryPageList(EmeEmeStandardPolicyBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EmeEmeStandardPolicy> lqw = buildQueryWrapper(bo);
        Page<EmeEmeStandardPolicyVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的政策文件列表
     *
     * @param bo 查询条件
     * @return 政策文件列表
     */
    @Override
    public List<EmeEmeStandardPolicyVo> queryList(EmeEmeStandardPolicyBo bo) {
        LambdaQueryWrapper<EmeEmeStandardPolicy> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<EmeEmeStandardPolicy> buildQueryWrapper(EmeEmeStandardPolicyBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EmeEmeStandardPolicy> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(EmeEmeStandardPolicy::getId);
        lqw.like(StringUtils.isNotBlank(bo.getName()), EmeEmeStandardPolicy::getName, bo.getName());
        lqw.eq(bo.getTheme() != null, EmeEmeStandardPolicy::getTheme, bo.getTheme());
        lqw.eq(bo.getCurrentLaw() != null, EmeEmeStandardPolicy::getCurrentLaw, bo.getCurrentLaw());
        lqw.eq(StringUtils.isNotBlank(bo.getPublishOffice()), EmeEmeStandardPolicy::getPublishOffice, bo.getPublishOffice());
        lqw.eq(StringUtils.isNotBlank(bo.getPublishNo()), EmeEmeStandardPolicy::getPublishNo, bo.getPublishNo());
        lqw.eq(bo.getPublishDate() != null, EmeEmeStandardPolicy::getPublishDate, bo.getPublishDate());
        lqw.eq(bo.getIdentifyDate() != null, EmeEmeStandardPolicy::getIdentifyDate, bo.getIdentifyDate());
        lqw.eq(bo.getReviewDate() != null, EmeEmeStandardPolicy::getReviewDate, bo.getReviewDate());
        lqw.eq(StringUtils.isNotBlank(bo.getContent()), EmeEmeStandardPolicy::getContent, bo.getContent());
        lqw.eq(StringUtils.isNotBlank(bo.getFile()), EmeEmeStandardPolicy::getFile, bo.getFile());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), EmeEmeStandardPolicy::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增政策文件
     *
     * @param bo 政策文件
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EmeEmeStandardPolicyBo bo) {
        EmeEmeStandardPolicy add = MapstructUtils.convert(bo, EmeEmeStandardPolicy.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改政策文件
     *
     * @param bo 政策文件
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EmeEmeStandardPolicyBo bo) {
        EmeEmeStandardPolicy update = MapstructUtils.convert(bo, EmeEmeStandardPolicy.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EmeEmeStandardPolicy entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除政策文件信息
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
