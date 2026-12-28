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
import org.dromara.domain.bo.ThreeInputTaskCheckItemBo;
import org.dromara.domain.vo.ThreeInputTaskCheckItemVo;
import org.dromara.domain.ThreeInputTaskCheckItem;
import org.dromara.mapper.ThreeInputTaskCheckItemMapper;
import org.dromara.service.IThreeInputTaskCheckItemService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 三录入-检查项信息Service业务层处理
 *
 * @author Lion Li
 * @date 2026-05-05
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class ThreeInputTaskCheckItemServiceImpl implements IThreeInputTaskCheckItemService {

    private final ThreeInputTaskCheckItemMapper baseMapper;

    /**
     * 查询三录入-检查项信息
     *
     * @param id 主键
     * @return 三录入-检查项信息
     */
    @Override
    public ThreeInputTaskCheckItemVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询三录入-检查项信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 三录入-检查项信息分页列表
     */
    @Override
    public TableDataInfo<ThreeInputTaskCheckItemVo> queryPageList(ThreeInputTaskCheckItemBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ThreeInputTaskCheckItem> lqw = buildQueryWrapper(bo);
        Page<ThreeInputTaskCheckItemVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的三录入-检查项信息列表
     *
     * @param bo 查询条件
     * @return 三录入-检查项信息列表
     */
    @Override
    public List<ThreeInputTaskCheckItemVo> queryList(ThreeInputTaskCheckItemBo bo) {
        LambdaQueryWrapper<ThreeInputTaskCheckItem> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ThreeInputTaskCheckItem> buildQueryWrapper(ThreeInputTaskCheckItemBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ThreeInputTaskCheckItem> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(ThreeInputTaskCheckItem::getId);
        lqw.eq(StringUtils.isNotBlank(bo.getGovCheckId()), ThreeInputTaskCheckItem::getGovCheckId, bo.getGovCheckId());
        lqw.eq(bo.getTaskId() != null, ThreeInputTaskCheckItem::getTaskId, bo.getTaskId());
        lqw.like(StringUtils.isNotBlank(bo.getCheckName()), ThreeInputTaskCheckItem::getCheckName, bo.getCheckName());
        lqw.eq(StringUtils.isNotBlank(bo.getCheckContent()), ThreeInputTaskCheckItem::getCheckContent, bo.getCheckContent());
        lqw.eq(StringUtils.isNotBlank(bo.getCheckWay()), ThreeInputTaskCheckItem::getCheckWay, bo.getCheckWay());
        lqw.eq(StringUtils.isNotBlank(bo.getCheckBasis()), ThreeInputTaskCheckItem::getCheckBasis, bo.getCheckBasis());
        lqw.eq(StringUtils.isNotBlank(bo.getApplicablePlace()), ThreeInputTaskCheckItem::getApplicablePlace, bo.getApplicablePlace());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), ThreeInputTaskCheckItem::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增三录入-检查项信息
     *
     * @param bo 三录入-检查项信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(ThreeInputTaskCheckItemBo bo) {
        ThreeInputTaskCheckItem add = MapstructUtils.convert(bo, ThreeInputTaskCheckItem.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改三录入-检查项信息
     *
     * @param bo 三录入-检查项信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(ThreeInputTaskCheckItemBo bo) {
        ThreeInputTaskCheckItem update = MapstructUtils.convert(bo, ThreeInputTaskCheckItem.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ThreeInputTaskCheckItem entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除三录入-检查项信息信息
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
