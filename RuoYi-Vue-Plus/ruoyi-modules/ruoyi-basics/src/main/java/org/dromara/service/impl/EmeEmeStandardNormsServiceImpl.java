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
import org.dromara.domain.bo.EmeEmeStandardNormsBo;
import org.dromara.domain.vo.EmeEmeStandardNormsVo;
import org.dromara.domain.EmeEmeStandardNorms;
import org.dromara.mapper.EmeEmeStandardNormsMapper;
import org.dromara.service.IEmeEmeStandardNormsService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 标准规范Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-26
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class EmeEmeStandardNormsServiceImpl implements IEmeEmeStandardNormsService {

    private final EmeEmeStandardNormsMapper baseMapper;

    /**
     * 查询标准规范
     *
     * @param id 主键
     * @return 标准规范
     */
    @Override
    public EmeEmeStandardNormsVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询标准规范列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 标准规范分页列表
     */
    @Override
    public TableDataInfo<EmeEmeStandardNormsVo> queryPageList(EmeEmeStandardNormsBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EmeEmeStandardNorms> lqw = buildQueryWrapper(bo);
        Page<EmeEmeStandardNormsVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的标准规范列表
     *
     * @param bo 查询条件
     * @return 标准规范列表
     */
    @Override
    public List<EmeEmeStandardNormsVo> queryList(EmeEmeStandardNormsBo bo) {
        LambdaQueryWrapper<EmeEmeStandardNorms> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<EmeEmeStandardNorms> buildQueryWrapper(EmeEmeStandardNormsBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EmeEmeStandardNorms> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(EmeEmeStandardNorms::getId);
        lqw.like(StringUtils.isNotBlank(bo.getName()), EmeEmeStandardNorms::getName, bo.getName());
        lqw.eq(StringUtils.isNotBlank(bo.getNo()), EmeEmeStandardNorms::getNo, bo.getNo());
        lqw.eq(bo.getIsRevise() != null, EmeEmeStandardNorms::getIsRevise, bo.getIsRevise());
        lqw.eq(StringUtils.isNotBlank(bo.getType()), EmeEmeStandardNorms::getType, bo.getType());
        lqw.eq(bo.getCoerceDegree() != null, EmeEmeStandardNorms::getCoerceDegree, bo.getCoerceDegree());
        lqw.eq(StringUtils.isNotBlank(bo.getOffice()), EmeEmeStandardNorms::getOffice, bo.getOffice());
        lqw.eq(StringUtils.isNotBlank(bo.getTechDept()), EmeEmeStandardNorms::getTechDept, bo.getTechDept());
        lqw.eq(StringUtils.isNotBlank(bo.getChinaClassifyNo()), EmeEmeStandardNorms::getChinaClassifyNo, bo.getChinaClassifyNo());
        lqw.eq(StringUtils.isNotBlank(bo.getInternationClassifyNo()), EmeEmeStandardNorms::getInternationClassifyNo, bo.getInternationClassifyNo());
        lqw.eq(bo.getPublishDate() != null, EmeEmeStandardNorms::getPublishDate, bo.getPublishDate());
        lqw.eq(bo.getExecuteDate() != null, EmeEmeStandardNorms::getExecuteDate, bo.getExecuteDate());
        lqw.eq(bo.getAbolishDate() != null, EmeEmeStandardNorms::getAbolishDate, bo.getAbolishDate());
        lqw.eq(bo.getIdentifyDate() != null, EmeEmeStandardNorms::getIdentifyDate, bo.getIdentifyDate());
        lqw.eq(bo.getReviewDate() != null, EmeEmeStandardNorms::getReviewDate, bo.getReviewDate());
        lqw.eq(bo.getCurrentLaw() != null, EmeEmeStandardNorms::getCurrentLaw, bo.getCurrentLaw());
        lqw.eq(StringUtils.isNotBlank(bo.getDraftOrg()), EmeEmeStandardNorms::getDraftOrg, bo.getDraftOrg());
        lqw.eq(StringUtils.isNotBlank(bo.getDraftPerson()), EmeEmeStandardNorms::getDraftPerson, bo.getDraftPerson());
        lqw.eq(StringUtils.isNotBlank(bo.getRecordNo()), EmeEmeStandardNorms::getRecordNo, bo.getRecordNo());
        lqw.eq(bo.getRecordDate() != null, EmeEmeStandardNorms::getRecordDate, bo.getRecordDate());
        lqw.like(StringUtils.isNotBlank(bo.getNoticeName()), EmeEmeStandardNorms::getNoticeName, bo.getNoticeName());
        lqw.eq(StringUtils.isNotBlank(bo.getNoticeAddr()), EmeEmeStandardNorms::getNoticeAddr, bo.getNoticeAddr());
        lqw.eq(StringUtils.isNotBlank(bo.getContent()), EmeEmeStandardNorms::getContent, bo.getContent());
        lqw.eq(StringUtils.isNotBlank(bo.getFile()), EmeEmeStandardNorms::getFile, bo.getFile());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), EmeEmeStandardNorms::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增标准规范
     *
     * @param bo 标准规范
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EmeEmeStandardNormsBo bo) {
        EmeEmeStandardNorms add = MapstructUtils.convert(bo, EmeEmeStandardNorms.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改标准规范
     *
     * @param bo 标准规范
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EmeEmeStandardNormsBo bo) {
        EmeEmeStandardNorms update = MapstructUtils.convert(bo, EmeEmeStandardNorms.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EmeEmeStandardNorms entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除标准规范信息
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
