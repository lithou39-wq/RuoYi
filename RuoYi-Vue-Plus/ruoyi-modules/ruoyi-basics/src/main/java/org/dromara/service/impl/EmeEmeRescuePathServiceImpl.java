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
import org.dromara.domain.bo.EmeEmeRescuePathBo;
import org.dromara.domain.vo.EmeEmeRescuePathVo;
import org.dromara.domain.EmeEmeRescuePath;
import org.dromara.mapper.EmeEmeRescuePathMapper;
import org.dromara.service.IEmeEmeRescuePathService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 应急救援路径Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-27
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class EmeEmeRescuePathServiceImpl implements IEmeEmeRescuePathService {

    private final EmeEmeRescuePathMapper baseMapper;

    /**
     * 查询应急救援路径
     *
     * @param id 主键
     * @return 应急救援路径
     */
    @Override
    public EmeEmeRescuePathVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询应急救援路径列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 应急救援路径分页列表
     */
    @Override
    public TableDataInfo<EmeEmeRescuePathVo> queryPageList(EmeEmeRescuePathBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EmeEmeRescuePath> lqw = buildQueryWrapper(bo);
        Page<EmeEmeRescuePathVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的应急救援路径列表
     *
     * @param bo 查询条件
     * @return 应急救援路径列表
     */
    @Override
    public List<EmeEmeRescuePathVo> queryList(EmeEmeRescuePathBo bo) {
        LambdaQueryWrapper<EmeEmeRescuePath> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<EmeEmeRescuePath> buildQueryWrapper(EmeEmeRescuePathBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EmeEmeRescuePath> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(EmeEmeRescuePath::getId);
        lqw.like(StringUtils.isNotBlank(bo.getName()), EmeEmeRescuePath::getName, bo.getName());
        lqw.eq(StringUtils.isNotBlank(bo.getPlotNo()), EmeEmeRescuePath::getPlotNo, bo.getPlotNo());
        lqw.eq(bo.getPlotType() != null, EmeEmeRescuePath::getPlotType, bo.getPlotType());
        lqw.eq(bo.getPassType() != null, EmeEmeRescuePath::getPassType, bo.getPassType());
        lqw.eq(StringUtils.isNotBlank(bo.getRescueFile()), EmeEmeRescuePath::getRescueFile, bo.getRescueFile());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), EmeEmeRescuePath::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增应急救援路径
     *
     * @param bo 应急救援路径
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EmeEmeRescuePathBo bo) {
        EmeEmeRescuePath add = MapstructUtils.convert(bo, EmeEmeRescuePath.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改应急救援路径
     *
     * @param bo 应急救援路径
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EmeEmeRescuePathBo bo) {
        EmeEmeRescuePath update = MapstructUtils.convert(bo, EmeEmeRescuePath.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EmeEmeRescuePath entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除应急救援路径信息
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
