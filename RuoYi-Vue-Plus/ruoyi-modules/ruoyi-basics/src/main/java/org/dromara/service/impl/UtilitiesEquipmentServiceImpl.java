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
import org.dromara.domain.bo.UtilitiesEquipmentBo;
import org.dromara.domain.vo.UtilitiesEquipmentVo;
import org.dromara.domain.UtilitiesEquipment;
import org.dromara.mapper.UtilitiesEquipmentMapper;
import org.dromara.service.IUtilitiesEquipmentService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 公用工程设备信息Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class UtilitiesEquipmentServiceImpl implements IUtilitiesEquipmentService {

    private final UtilitiesEquipmentMapper baseMapper;

    /**
     * 查询公用工程设备信息
     *
     * @param id 主键
     * @return 公用工程设备信息
     */
    @Override
    public UtilitiesEquipmentVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询公用工程设备信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 公用工程设备信息分页列表
     */
    @Override
    public TableDataInfo<UtilitiesEquipmentVo> queryPageList(UtilitiesEquipmentBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<UtilitiesEquipment> lqw = buildQueryWrapper(bo);
        Page<UtilitiesEquipmentVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的公用工程设备信息列表
     *
     * @param bo 查询条件
     * @return 公用工程设备信息列表
     */
    @Override
    public List<UtilitiesEquipmentVo> queryList(UtilitiesEquipmentBo bo) {
        LambdaQueryWrapper<UtilitiesEquipment> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<UtilitiesEquipment> buildQueryWrapper(UtilitiesEquipmentBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<UtilitiesEquipment> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(UtilitiesEquipment::getId);
        lqw.eq(StringUtils.isNotBlank(bo.getEquipmentCode()), UtilitiesEquipment::getEquipmentCode, bo.getEquipmentCode());
        lqw.like(StringUtils.isNotBlank(bo.getEquipmentName()), UtilitiesEquipment::getEquipmentName, bo.getEquipmentName());
        lqw.eq(bo.getEquipmentType() != null, UtilitiesEquipment::getEquipmentType, bo.getEquipmentType());
        lqw.eq(StringUtils.isNotBlank(bo.getEquipmentLocation()), UtilitiesEquipment::getEquipmentLocation, bo.getEquipmentLocation());
        lqw.eq(bo.getEquipmentStatus() != null, UtilitiesEquipment::getEquipmentStatus, bo.getEquipmentStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getEquipmentFactory()), UtilitiesEquipment::getEquipmentFactory, bo.getEquipmentFactory());
        lqw.eq(StringUtils.isNotBlank(bo.getEquipmentModel()), UtilitiesEquipment::getEquipmentModel, bo.getEquipmentModel());
        lqw.eq(StringUtils.isNotBlank(bo.getLeaderPerson()), UtilitiesEquipment::getLeaderPerson, bo.getLeaderPerson());
        lqw.eq(StringUtils.isNotBlank(bo.getLeaderTel()), UtilitiesEquipment::getLeaderTel, bo.getLeaderTel());
        lqw.eq(StringUtils.isNotBlank(bo.getGeo()), UtilitiesEquipment::getGeo, bo.getGeo());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), UtilitiesEquipment::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增公用工程设备信息
     *
     * @param bo 公用工程设备信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(UtilitiesEquipmentBo bo) {
        UtilitiesEquipment add = MapstructUtils.convert(bo, UtilitiesEquipment.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改公用工程设备信息
     *
     * @param bo 公用工程设备信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(UtilitiesEquipmentBo bo) {
        UtilitiesEquipment update = MapstructUtils.convert(bo, UtilitiesEquipment.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(UtilitiesEquipment entity) {
        // 校验设备编号唯一性
        LambdaQueryWrapper<UtilitiesEquipment> lqw = Wrappers.lambdaQuery();
        lqw.eq(UtilitiesEquipment::getEquipmentCode, entity.getEquipmentCode());
        if (entity.getId() != null) {
            lqw.ne(UtilitiesEquipment::getId, entity.getId());
        }
        if (baseMapper.exists(lqw)) {
            throw new ServiceException("设备编号 [" + entity.getEquipmentCode() + "] 已存在，请勿重复添加");
        }
    }

    /**
     * 校验并批量删除公用工程设备信息信息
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
