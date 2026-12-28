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
import org.dromara.domain.bo.EmeEmeStandardRegulationsBo;
import org.dromara.domain.vo.EmeEmeStandardRegulationsVo;
import org.dromara.domain.EmeEmeStandardRegulations;
import org.dromara.mapper.EmeEmeStandardRegulationsMapper;
import org.dromara.service.IEmeEmeStandardRegulationsService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 规章制度Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-26
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class EmeEmeStandardRegulationsServiceImpl implements IEmeEmeStandardRegulationsService {

    private final EmeEmeStandardRegulationsMapper baseMapper;

    /**
     * 查询规章制度
     *
     * @param id 主键
     * @return 规章制度
     */
    @Override
    public EmeEmeStandardRegulationsVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询规章制度列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 规章制度分页列表
     */
    @Override
    public TableDataInfo<EmeEmeStandardRegulationsVo> queryPageList(EmeEmeStandardRegulationsBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EmeEmeStandardRegulations> lqw = buildQueryWrapper(bo);
        Page<EmeEmeStandardRegulationsVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的规章制度列表
     *
     * @param bo 查询条件
     * @return 规章制度列表
     */
    @Override
    public List<EmeEmeStandardRegulationsVo> queryList(EmeEmeStandardRegulationsBo bo) {
        LambdaQueryWrapper<EmeEmeStandardRegulations> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<EmeEmeStandardRegulations> buildQueryWrapper(EmeEmeStandardRegulationsBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EmeEmeStandardRegulations> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(EmeEmeStandardRegulations::getId);
        lqw.like(StringUtils.isNotBlank(bo.getName()), EmeEmeStandardRegulations::getName, bo.getName());
        lqw.eq(StringUtils.isNotBlank(bo.getNo()), EmeEmeStandardRegulations::getNo, bo.getNo());
        lqw.eq(StringUtils.isNotBlank(bo.getPublishDepartment()), EmeEmeStandardRegulations::getPublishDepartment, bo.getPublishDepartment());
        lqw.eq(bo.getPublishDate() != null, EmeEmeStandardRegulations::getPublishDate, bo.getPublishDate());
        lqw.eq(bo.getExecuteDate() != null, EmeEmeStandardRegulations::getExecuteDate, bo.getExecuteDate());
        lqw.eq(bo.getCurrentLaw() != null, EmeEmeStandardRegulations::getCurrentLaw, bo.getCurrentLaw());
        lqw.eq(StringUtils.isNotBlank(bo.getContent()), EmeEmeStandardRegulations::getContent, bo.getContent());
        lqw.eq(StringUtils.isNotBlank(bo.getCheckPerson()), EmeEmeStandardRegulations::getCheckPerson, bo.getCheckPerson());
        lqw.eq(StringUtils.isNotBlank(bo.getComment()), EmeEmeStandardRegulations::getComment, bo.getComment());
        lqw.eq(bo.getCheckDate() != null, EmeEmeStandardRegulations::getCheckDate, bo.getCheckDate());
        lqw.eq(StringUtils.isNotBlank(bo.getFile()), EmeEmeStandardRegulations::getFile, bo.getFile());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), EmeEmeStandardRegulations::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增规章制度
     *
     * @param bo 规章制度
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EmeEmeStandardRegulationsBo bo) {
        EmeEmeStandardRegulations add = MapstructUtils.convert(bo, EmeEmeStandardRegulations.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改规章制度
     *
     * @param bo 规章制度
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EmeEmeStandardRegulationsBo bo) {
        EmeEmeStandardRegulations update = MapstructUtils.convert(bo, EmeEmeStandardRegulations.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EmeEmeStandardRegulations entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除规章制度信息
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
