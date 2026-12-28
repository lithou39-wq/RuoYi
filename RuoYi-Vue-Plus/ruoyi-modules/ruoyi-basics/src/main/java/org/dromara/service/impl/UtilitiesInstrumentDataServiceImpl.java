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
import org.dromara.domain.bo.UtilitiesInstrumentDataBo;
import org.dromara.domain.vo.UtilitiesInstrumentDataVo;
import org.dromara.domain.UtilitiesInstrumentData;
import org.dromara.mapper.UtilitiesInstrumentDataMapper;
import org.dromara.service.IUtilitiesInstrumentDataService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 公用工程数据在线检测Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class UtilitiesInstrumentDataServiceImpl implements IUtilitiesInstrumentDataService {

    private final UtilitiesInstrumentDataMapper baseMapper;

    /**
     * 查询公用工程数据在线检测
     *
     * @param id 主键
     * @return 公用工程数据在线检测
     */
    @Override
    public UtilitiesInstrumentDataVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询公用工程数据在线检测列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 公用工程数据在线检测分页列表
     */
    @Override
    public TableDataInfo<UtilitiesInstrumentDataVo> queryPageList(UtilitiesInstrumentDataBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<UtilitiesInstrumentData> lqw = buildQueryWrapper(bo);
        Page<UtilitiesInstrumentDataVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的公用工程数据在线检测列表
     *
     * @param bo 查询条件
     * @return 公用工程数据在线检测列表
     */
    @Override
    public List<UtilitiesInstrumentDataVo> queryList(UtilitiesInstrumentDataBo bo) {
        LambdaQueryWrapper<UtilitiesInstrumentData> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<UtilitiesInstrumentData> buildQueryWrapper(UtilitiesInstrumentDataBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<UtilitiesInstrumentData> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(UtilitiesInstrumentData::getId);
        lqw.eq(StringUtils.isNotBlank(bo.getEquipmentCode()), UtilitiesInstrumentData::getEquipmentCode, bo.getEquipmentCode());
        lqw.eq(StringUtils.isNotBlank(bo.getInstrumentCode()), UtilitiesInstrumentData::getInstrumentCode, bo.getInstrumentCode());
        lqw.eq(bo.getInstrumentDate() != null, UtilitiesInstrumentData::getInstrumentDate, bo.getInstrumentDate());
        lqw.eq(StringUtils.isNotBlank(bo.getClock()), UtilitiesInstrumentData::getClock, bo.getClock());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), UtilitiesInstrumentData::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增公用工程数据在线检测
     *
     * @param bo 公用工程数据在线检测
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(UtilitiesInstrumentDataBo bo) {
        UtilitiesInstrumentData add = MapstructUtils.convert(bo, UtilitiesInstrumentData.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改公用工程数据在线检测
     *
     * @param bo 公用工程数据在线检测
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(UtilitiesInstrumentDataBo bo) {
        UtilitiesInstrumentData update = MapstructUtils.convert(bo, UtilitiesInstrumentData.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(UtilitiesInstrumentData entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除公用工程数据在线检测信息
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
