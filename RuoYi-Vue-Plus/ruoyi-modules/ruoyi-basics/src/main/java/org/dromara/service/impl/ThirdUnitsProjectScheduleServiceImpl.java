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
import org.dromara.domain.vo.ThirdUnitsProjectInfoVo;
import org.springframework.stereotype.Service;
import org.dromara.domain.bo.ThirdUnitsProjectScheduleBo;
import org.dromara.domain.vo.ThirdUnitsProjectScheduleVo;
import org.dromara.domain.ThirdUnitsProjectSchedule;
import org.dromara.mapper.ThirdUnitsProjectScheduleMapper;
import org.dromara.service.IThirdUnitsProjectScheduleService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 第三方单位项目进度Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class ThirdUnitsProjectScheduleServiceImpl implements IThirdUnitsProjectScheduleService {

    private final ThirdUnitsProjectScheduleMapper baseMapper;
    private final ThirdUnitsProjectInfoServiceImpl thirdUnitsProjectInfoService;
    /**
     * 查询第三方单位项目进度
     *
     * @param id 主键
     * @return 第三方单位项目进度
     */
    @Override
    public ThirdUnitsProjectScheduleVo queryById(Long id){
        ThirdUnitsProjectScheduleVo thirdUnitsProjectScheduleVo = baseMapper.selectVoById(id);
        fillExtraFields(thirdUnitsProjectScheduleVo);
        return thirdUnitsProjectScheduleVo;
    }

    /**
     * 分页查询第三方单位项目进度列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 第三方单位项目进度分页列表
     */
    @Override
    public TableDataInfo<ThirdUnitsProjectScheduleVo> queryPageList(ThirdUnitsProjectScheduleBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ThirdUnitsProjectSchedule> lqw = buildQueryWrapper(bo);
        Page<ThirdUnitsProjectScheduleVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        result.getRecords().forEach(this::fillExtraFields);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的第三方单位项目进度列表
     *
     * @param bo 查询条件
     * @return 第三方单位项目进度列表
     */
    @Override
    public List<ThirdUnitsProjectScheduleVo> queryList(ThirdUnitsProjectScheduleBo bo) {
        LambdaQueryWrapper<ThirdUnitsProjectSchedule> lqw = buildQueryWrapper(bo);
        List<ThirdUnitsProjectScheduleVo> list = baseMapper.selectVoList(lqw);
        list.forEach(this::fillExtraFields);
        return list;
    }

    /**
     * 填充额外字段
     */
    private void fillExtraFields(ThirdUnitsProjectScheduleVo vo) {
        if (vo == null) {
            return;
        }
        if (vo.getThirdUnitProjectId() != null) {
            ThirdUnitsProjectInfoVo thirdUnitsProjectInfoVo = thirdUnitsProjectInfoService.queryById(vo.getThirdUnitProjectId());
            if (thirdUnitsProjectInfoVo != null) {
                vo.setThirdUnitProjectName(thirdUnitsProjectInfoVo.getProjectName());
            }
        }
    }

    private LambdaQueryWrapper<ThirdUnitsProjectSchedule> buildQueryWrapper(ThirdUnitsProjectScheduleBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ThirdUnitsProjectSchedule> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(ThirdUnitsProjectSchedule::getId);
        lqw.eq(bo.getThirdUnitProjectId() != null, ThirdUnitsProjectSchedule::getThirdUnitProjectId, bo.getThirdUnitProjectId());
        lqw.eq(bo.getProjectDate() != null, ThirdUnitsProjectSchedule::getProjectDate, bo.getProjectDate());
        lqw.eq(StringUtils.isNotBlank(bo.getProcessContent()), ThirdUnitsProjectSchedule::getProcessContent, bo.getProcessContent());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), ThirdUnitsProjectSchedule::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增第三方单位项目进度
     *
     * @param bo 第三方单位项目进度
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(ThirdUnitsProjectScheduleBo bo) {
        ThirdUnitsProjectSchedule add = MapstructUtils.convert(bo, ThirdUnitsProjectSchedule.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改第三方单位项目进度
     *
     * @param bo 第三方单位项目进度
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(ThirdUnitsProjectScheduleBo bo) {
        ThirdUnitsProjectSchedule update = MapstructUtils.convert(bo, ThirdUnitsProjectSchedule.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ThirdUnitsProjectSchedule entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除第三方单位项目进度信息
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
