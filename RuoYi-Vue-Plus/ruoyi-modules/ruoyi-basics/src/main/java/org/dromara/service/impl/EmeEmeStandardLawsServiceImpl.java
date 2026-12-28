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
import org.dromara.domain.bo.EmeEmeStandardLawsBo;
import org.dromara.domain.vo.EmeEmeStandardLawsVo;
import org.dromara.domain.EmeEmeStandardLaws;
import org.dromara.mapper.EmeEmeStandardLawsMapper;
import org.dromara.service.IEmeEmeStandardLawsService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 法律法规Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-26
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class EmeEmeStandardLawsServiceImpl implements IEmeEmeStandardLawsService {

    private final EmeEmeStandardLawsMapper baseMapper;

    /**
     * 查询法律法规
     *
     * @param id 主键
     * @return 法律法规
     */
    @Override
    public EmeEmeStandardLawsVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询法律法规列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 法律法规分页列表
     */
    @Override
    public TableDataInfo<EmeEmeStandardLawsVo> queryPageList(EmeEmeStandardLawsBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EmeEmeStandardLaws> lqw = buildQueryWrapper(bo);
        Page<EmeEmeStandardLawsVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的法律法规列表
     *
     * @param bo 查询条件
     * @return 法律法规列表
     */
    @Override
    public List<EmeEmeStandardLawsVo> queryList(EmeEmeStandardLawsBo bo) {
        LambdaQueryWrapper<EmeEmeStandardLaws> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<EmeEmeStandardLaws> buildQueryWrapper(EmeEmeStandardLawsBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EmeEmeStandardLaws> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(EmeEmeStandardLaws::getId);
        lqw.eq(StringUtils.isNotBlank(bo.getTitle()), EmeEmeStandardLaws::getTitle, bo.getTitle());
        lqw.eq(StringUtils.isNotBlank(bo.getCode()), EmeEmeStandardLaws::getCode, bo.getCode());
        lqw.eq(StringUtils.isNotBlank(bo.getType()), EmeEmeStandardLaws::getType, bo.getType());
        lqw.eq(StringUtils.isNotBlank(bo.getSummary()), EmeEmeStandardLaws::getSummary, bo.getSummary());
        lqw.eq(StringUtils.isNotBlank(bo.getOffice()), EmeEmeStandardLaws::getOffice, bo.getOffice());
        lqw.eq(StringUtils.isNotBlank(bo.getPublishNo()), EmeEmeStandardLaws::getPublishNo, bo.getPublishNo());
        lqw.eq(bo.getPublishDate() != null, EmeEmeStandardLaws::getPublishDate, bo.getPublishDate());
        lqw.eq(bo.getExecuteDate() != null, EmeEmeStandardLaws::getExecuteDate, bo.getExecuteDate());
        lqw.eq(bo.getCoerceDegree() != null, EmeEmeStandardLaws::getCoerceDegree, bo.getCoerceDegree());
        lqw.eq(bo.getCurrentLaw() != null, EmeEmeStandardLaws::getCurrentLaw, bo.getCurrentLaw());
        lqw.eq(bo.getAbolishDate() != null, EmeEmeStandardLaws::getAbolishDate, bo.getAbolishDate());
        lqw.eq(bo.getIdentifyDate() != null, EmeEmeStandardLaws::getIdentifyDate, bo.getIdentifyDate());
        lqw.eq(bo.getReviewDate() != null, EmeEmeStandardLaws::getReviewDate, bo.getReviewDate());
        lqw.eq(StringUtils.isNotBlank(bo.getNote()), EmeEmeStandardLaws::getNote, bo.getNote());
        lqw.eq(StringUtils.isNotBlank(bo.getContent()), EmeEmeStandardLaws::getContent, bo.getContent());
        lqw.eq(StringUtils.isNotBlank(bo.getFile()), EmeEmeStandardLaws::getFile, bo.getFile());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), EmeEmeStandardLaws::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增法律法规
     *
     * @param bo 法律法规
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EmeEmeStandardLawsBo bo) {
        EmeEmeStandardLaws add = MapstructUtils.convert(bo, EmeEmeStandardLaws.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改法律法规
     *
     * @param bo 法律法规
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EmeEmeStandardLawsBo bo) {
        EmeEmeStandardLaws update = MapstructUtils.convert(bo, EmeEmeStandardLaws.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EmeEmeStandardLaws entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除法律法规信息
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
