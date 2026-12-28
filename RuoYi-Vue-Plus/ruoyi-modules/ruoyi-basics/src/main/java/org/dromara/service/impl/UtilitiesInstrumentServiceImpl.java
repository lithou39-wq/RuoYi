package org.dromara.service.impl;

import org.dromara.common.core.exception.ServiceException;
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
import org.dromara.domain.bo.UtilitiesInstrumentBo;
import org.dromara.domain.vo.UtilitiesInstrumentVo;
import org.dromara.domain.UtilitiesInstrument;
import org.dromara.mapper.UtilitiesInstrumentMapper;
import org.dromara.service.IUtilitiesInstrumentService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 公用工程仪信息Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class UtilitiesInstrumentServiceImpl implements IUtilitiesInstrumentService {

    private final UtilitiesInstrumentMapper baseMapper;

    /**
     * 查询公用工程仪信息
     *
     * @param id 主键
     * @return 公用工程仪信息
     */
    @Override
    public UtilitiesInstrumentVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询公用工程仪信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 公用工程仪信息分页列表
     */
    @Override
    public TableDataInfo<UtilitiesInstrumentVo> queryPageList(UtilitiesInstrumentBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<UtilitiesInstrument> lqw = buildQueryWrapper(bo);
        Page<UtilitiesInstrumentVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的公用工程仪信息列表
     *
     * @param bo 查询条件
     * @return 公用工程仪信息列表
     */
    @Override
    public List<UtilitiesInstrumentVo> queryList(UtilitiesInstrumentBo bo) {
        LambdaQueryWrapper<UtilitiesInstrument> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<UtilitiesInstrument> buildQueryWrapper(UtilitiesInstrumentBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<UtilitiesInstrument> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(UtilitiesInstrument::getId);
        lqw.eq(StringUtils.isNotBlank(bo.getEquipmentCode()), UtilitiesInstrument::getEquipmentCode, bo.getEquipmentCode());
        lqw.like(StringUtils.isNotBlank(bo.getInstrumentName()), UtilitiesInstrument::getInstrumentName, bo.getInstrumentName());
        lqw.eq(StringUtils.isNotBlank(bo.getInstrumentCode()), UtilitiesInstrument::getInstrumentCode, bo.getInstrumentCode());
        lqw.eq(StringUtils.isNotBlank(bo.getInstrumentLocation()), UtilitiesInstrument::getInstrumentLocation, bo.getInstrumentLocation());
        lqw.eq(bo.getInstrumentDate() != null, UtilitiesInstrument::getInstrumentDate, bo.getInstrumentDate());
        lqw.eq(bo.getInstrumentStatus() != null, UtilitiesInstrument::getInstrumentStatus, bo.getInstrumentStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getInstrumentBrand()), UtilitiesInstrument::getInstrumentBrand, bo.getInstrumentBrand());
        lqw.eq(StringUtils.isNotBlank(bo.getInstrumentModel()), UtilitiesInstrument::getInstrumentModel, bo.getInstrumentModel());
        lqw.eq(StringUtils.isNotBlank(bo.getGeo()), UtilitiesInstrument::getGeo, bo.getGeo());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), UtilitiesInstrument::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增公用工程仪信息
     *
     * @param bo 公用工程仪信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(UtilitiesInstrumentBo bo) {
        UtilitiesInstrument add = MapstructUtils.convert(bo, UtilitiesInstrument.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改公用工程仪信息
     *
     * @param bo 公用工程仪信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(UtilitiesInstrumentBo bo) {
        UtilitiesInstrument update = MapstructUtils.convert(bo, UtilitiesInstrument.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(UtilitiesInstrument entity) {
        // 校验仪表编号唯一性
        LambdaQueryWrapper<UtilitiesInstrument> lqw = Wrappers.lambdaQuery();
        lqw.eq(UtilitiesInstrument::getInstrumentCode, entity.getInstrumentCode());
        if (entity.getId() != null) {
            lqw.ne(UtilitiesInstrument::getId, entity.getId());
        }
        if (baseMapper.exists(lqw)) {
            throw new ServiceException("仪表编号 [" + entity.getInstrumentCode() + "] 已存在，请勿重复添加");
        }
    }

    /**
     * 校验并批量删除公用工程仪信息信息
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
