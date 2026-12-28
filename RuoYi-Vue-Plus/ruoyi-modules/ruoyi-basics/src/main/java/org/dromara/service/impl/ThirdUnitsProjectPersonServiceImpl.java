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
import org.dromara.domain.vo.ThirdUnitsPersonVo;
import org.dromara.domain.vo.ThirdUnitsProjectInfoVo;
import org.dromara.domain.vo.ThirdUnitsVo;
import org.springframework.stereotype.Service;
import org.dromara.domain.bo.ThirdUnitsProjectPersonBo;
import org.dromara.domain.vo.ThirdUnitsProjectPersonVo;
import org.dromara.domain.ThirdUnitsProjectPerson;
import org.dromara.mapper.ThirdUnitsProjectPersonMapper;
import org.dromara.service.IThirdUnitsProjectPersonService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 第三方单位项目人员Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class ThirdUnitsProjectPersonServiceImpl implements IThirdUnitsProjectPersonService {

    private final ThirdUnitsProjectPersonMapper baseMapper;
    private final ThirdUnitsProjectInfoServiceImpl thirdUnitsProjectInfoService;
    private final ThirdUnitsPersonServiceImpl thirdUnitsPersonService;
    /**
     * 查询第三方单位项目人员
     *
     * @param id 主键
     * @return 第三方单位项目人员
     */
    @Override
    public ThirdUnitsProjectPersonVo queryById(Long id){
        ThirdUnitsProjectPersonVo thirdUnitsProjectPersonVo = baseMapper.selectVoById(id);
        fillExtraFields(thirdUnitsProjectPersonVo);
        return thirdUnitsProjectPersonVo;
    }

    /**
     * 分页查询第三方单位项目人员列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 第三方单位项目人员分页列表
     */
    @Override
    public TableDataInfo<ThirdUnitsProjectPersonVo> queryPageList(ThirdUnitsProjectPersonBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ThirdUnitsProjectPerson> lqw = buildQueryWrapper(bo);
        Page<ThirdUnitsProjectPersonVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        result.getRecords().forEach(this::fillExtraFields);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的第三方单位项目人员列表
     *
     * @param bo 查询条件
     * @return 第三方单位项目人员列表
     */
    @Override
    public List<ThirdUnitsProjectPersonVo> queryList(ThirdUnitsProjectPersonBo bo) {
        LambdaQueryWrapper<ThirdUnitsProjectPerson> lqw = buildQueryWrapper(bo);
        List<ThirdUnitsProjectPersonVo> list = baseMapper.selectVoList(lqw);
        list.forEach(this::fillExtraFields);
        return list;
    }

    /**
     * 填充额外字段
     */
    private void fillExtraFields(ThirdUnitsProjectPersonVo vo) {
        if (vo == null) {
            return;
        }
        if (vo.getThirdUnitPersonId() != null) {
            ThirdUnitsPersonVo thirdUnitsPersonVo = thirdUnitsPersonService.queryById(vo.getThirdUnitPersonId());
            if (thirdUnitsPersonVo != null) {
                vo.setThirdUnitPersonName(thirdUnitsPersonVo.getPersonName());
                vo.setThirdUnitName(thirdUnitsPersonVo.getThirdUnitsName());
            }
        }
        if (vo.getThirdUnitProjectId() != null) {
            ThirdUnitsProjectInfoVo thirdUnitsProjectInfoVo = thirdUnitsProjectInfoService.queryById(vo.getThirdUnitProjectId());
            if (thirdUnitsProjectInfoVo != null) {
                vo.setThirdUnitProjectName(thirdUnitsProjectInfoVo.getProjectName());
            }
        }
    }

    private LambdaQueryWrapper<ThirdUnitsProjectPerson> buildQueryWrapper(ThirdUnitsProjectPersonBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ThirdUnitsProjectPerson> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(ThirdUnitsProjectPerson::getId);
        lqw.eq(bo.getThirdUnitId() != null, ThirdUnitsProjectPerson::getThirdUnitId, bo.getThirdUnitId());
        lqw.eq(bo.getThirdUnitProjectId() != null, ThirdUnitsProjectPerson::getThirdUnitProjectId, bo.getThirdUnitProjectId());
        lqw.eq(bo.getThirdUnitPersonId() != null, ThirdUnitsProjectPerson::getThirdUnitPersonId, bo.getThirdUnitPersonId());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), ThirdUnitsProjectPerson::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增第三方单位项目人员
     *
     * @param bo 第三方单位项目人员
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(ThirdUnitsProjectPersonBo bo) {
        ThirdUnitsProjectPerson add = MapstructUtils.convert(bo, ThirdUnitsProjectPerson.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改第三方单位项目人员
     *
     * @param bo 第三方单位项目人员
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(ThirdUnitsProjectPersonBo bo) {
        ThirdUnitsProjectPerson update = MapstructUtils.convert(bo, ThirdUnitsProjectPerson.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ThirdUnitsProjectPerson entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除第三方单位项目人员信息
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
