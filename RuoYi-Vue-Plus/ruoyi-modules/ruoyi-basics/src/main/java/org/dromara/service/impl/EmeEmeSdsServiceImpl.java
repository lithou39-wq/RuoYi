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
import org.dromara.domain.bo.EmeEmeSdsBo;
import org.dromara.domain.vo.EmeEmeSdsVo;
import org.dromara.domain.EmeEmeSds;
import org.dromara.mapper.EmeEmeSdsMapper;
import org.dromara.service.IEmeEmeSdsService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 应急危化品库Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-26
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class EmeEmeSdsServiceImpl implements IEmeEmeSdsService {

    private final EmeEmeSdsMapper baseMapper;

    /**
     * 查询应急危化品库
     *
     * @param id 主键
     * @return 应急危化品库
     */
    @Override
    public EmeEmeSdsVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询应急危化品库列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 应急危化品库分页列表
     */
    @Override
    public TableDataInfo<EmeEmeSdsVo> queryPageList(EmeEmeSdsBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EmeEmeSds> lqw = buildQueryWrapper(bo);
        Page<EmeEmeSdsVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的应急危化品库列表
     *
     * @param bo 查询条件
     * @return 应急危化品库列表
     */
    @Override
    public List<EmeEmeSdsVo> queryList(EmeEmeSdsBo bo) {
        LambdaQueryWrapper<EmeEmeSds> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<EmeEmeSds> buildQueryWrapper(EmeEmeSdsBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EmeEmeSds> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(EmeEmeSds::getId);
        lqw.like(StringUtils.isNotBlank(bo.getSdsName()), EmeEmeSds::getSdsName, bo.getSdsName());
        lqw.eq(StringUtils.isNotBlank(bo.getCasNo()), EmeEmeSds::getCasNo, bo.getCasNo());
        lqw.like(StringUtils.isNotBlank(bo.getAliasName()), EmeEmeSds::getAliasName, bo.getAliasName());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), EmeEmeSds::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增应急危化品库
     *
     * @param bo 应急危化品库
     * @return 是否新增成功
     */
    @Override
    public Long insertByBo(EmeEmeSdsBo bo) {
        EmeEmeSds add = MapstructUtils.convert(bo, EmeEmeSds.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return add.getId();
    }

    /**
     * 修改应急危化品库
     *
     * @param bo 应急危化品库
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EmeEmeSdsBo bo) {
        EmeEmeSds update = MapstructUtils.convert(bo, EmeEmeSds.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EmeEmeSds entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除应急危化品库信息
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
