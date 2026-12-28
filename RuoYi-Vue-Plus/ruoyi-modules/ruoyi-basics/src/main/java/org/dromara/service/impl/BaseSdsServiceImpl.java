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
import org.dromara.domain.bo.BaseSdsBo;
import org.dromara.domain.vo.BaseSdsVo;
import org.dromara.domain.BaseSds;
import org.dromara.mapper.BaseSdsMapper;
import org.dromara.service.IBaseSdsService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 重点监管化学品信息Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-13
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class BaseSdsServiceImpl implements IBaseSdsService {

    private final BaseSdsMapper baseMapper;

    /**
     * 查询重点监管化学品信息
     *
     * @param id 主键
     * @return 重点监管化学品信息
     */
    @Override
    public BaseSdsVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询重点监管化学品信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 重点监管化学品信息分页列表
     */
    @Override
    public TableDataInfo<BaseSdsVo> queryPageList(BaseSdsBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<BaseSds> lqw = buildQueryWrapper(bo);
        Page<BaseSdsVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的重点监管化学品信息列表
     *
     * @param bo 查询条件
     * @return 重点监管化学品信息列表
     */
    @Override
    public List<BaseSdsVo> queryList(BaseSdsBo bo) {
        LambdaQueryWrapper<BaseSds> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<BaseSds> buildQueryWrapper(BaseSdsBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<BaseSds> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(BaseSds::getId);
        lqw.like(StringUtils.isNotBlank(bo.getSdsName()), BaseSds::getSdsName, bo.getSdsName());
        lqw.eq(StringUtils.isNotBlank(bo.getCasNo()), BaseSds::getCasNo, bo.getCasNo());
        lqw.eq(StringUtils.isNotBlank(bo.getAlias()), BaseSds::getAlias, bo.getAlias());
        lqw.like(StringUtils.isNotBlank(bo.getEnglishName()), BaseSds::getEnglishName, bo.getEnglishName());
        lqw.eq(bo.getKeySupervisionStatus() != null, BaseSds::getKeySupervisionStatus, bo.getKeySupervisionStatus());
        lqw.eq(bo.getMakePoisonStatus() != null, BaseSds::getMakePoisonStatus, bo.getMakePoisonStatus());
        lqw.eq(bo.getHypertoxicStatus() != null, BaseSds::getHypertoxicStatus, bo.getHypertoxicStatus());
        lqw.eq(bo.getExplosiveStatus() != null, BaseSds::getExplosiveStatus, bo.getExplosiveStatus());
        lqw.eq(bo.getChemicalType() != null, BaseSds::getChemicalType, bo.getChemicalType());
        lqw.eq(bo.getChemicalStatus() != null, BaseSds::getChemicalStatus, bo.getChemicalStatus());
        lqw.eq(bo.getChemicalFunction() != null, BaseSds::getChemicalFunction, bo.getChemicalFunction());
        lqw.eq(bo.getReserve() != null, BaseSds::getReserve, bo.getReserve());
        lqw.eq(bo.getCapacity() != null, BaseSds::getCapacity, bo.getCapacity());
        lqw.eq(bo.getAnnualMaxCapacity() != null, BaseSds::getAnnualMaxCapacity, bo.getAnnualMaxCapacity());
        lqw.eq(bo.getActualCapacity() != null, BaseSds::getActualCapacity, bo.getActualCapacity());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), BaseSds::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增重点监管化学品信息
     *
     * @param bo 重点监管化学品信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(BaseSdsBo bo) {
        BaseSds add = MapstructUtils.convert(bo, BaseSds.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改重点监管化学品信息
     *
     * @param bo 重点监管化学品信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(BaseSdsBo bo) {
        BaseSds update = MapstructUtils.convert(bo, BaseSds.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(BaseSds entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除重点监管化学品信息信息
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
