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
import org.dromara.domain.ThirdUnitsProjectInfo;
import org.dromara.domain.vo.ThirdUnitsPersonVo;
import org.dromara.domain.vo.ThirdUnitsProjectInfoVo;
import org.dromara.domain.vo.ThirdUnitsVo;
import org.springframework.stereotype.Service;
import org.dromara.domain.bo.ThirdUnitsServiceRecordBo;
import org.dromara.domain.vo.ThirdUnitsServiceRecordVo;
import org.dromara.domain.ThirdUnitsServiceRecord;
import org.dromara.mapper.ThirdUnitsServiceRecordMapper;
import org.dromara.service.IThirdUnitsServiceRecordService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 第三方单位服务记录登记Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class ThirdUnitsServiceRecordServiceImpl implements IThirdUnitsServiceRecordService {

    private final ThirdUnitsServiceRecordMapper baseMapper;
    private final ThirdUnitsProjectInfoServiceImpl thirdUnitsProjectInfoService;

    /**
     * 查询第三方单位服务记录登记
     *
     * @param id 主键
     * @return 第三方单位服务记录登记
     */
    @Override
    public ThirdUnitsServiceRecordVo queryById(Long id){
        ThirdUnitsServiceRecordVo thirdUnitsServiceRecordVo = baseMapper.selectVoById(id);
        fillExtraFields(thirdUnitsServiceRecordVo);
        return thirdUnitsServiceRecordVo;
    }

    /**
     * 分页查询第三方单位服务记录登记列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 第三方单位服务记录登记分页列表
     */
    @Override
    public TableDataInfo<ThirdUnitsServiceRecordVo> queryPageList(ThirdUnitsServiceRecordBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ThirdUnitsServiceRecord> lqw = buildQueryWrapper(bo);
        Page<ThirdUnitsServiceRecordVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        result.getRecords().forEach(this::fillExtraFields);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的第三方单位服务记录登记列表
     *
     * @param bo 查询条件
     * @return 第三方单位服务记录登记列表
     */
    @Override
    public List<ThirdUnitsServiceRecordVo> queryList(ThirdUnitsServiceRecordBo bo) {
        LambdaQueryWrapper<ThirdUnitsServiceRecord> lqw = buildQueryWrapper(bo);
        List<ThirdUnitsServiceRecordVo> list = baseMapper.selectVoList(lqw);
        list.forEach(this::fillExtraFields);
        return list;
    }

    /**
     * 填充额外字段
     */
    private void fillExtraFields(ThirdUnitsServiceRecordVo vo) {
        if (vo == null) {
            return;
        }
        if (vo.getThirdUnitProjectId() != null) {
            ThirdUnitsProjectInfoVo thirdUnitsProjectInfoVo = thirdUnitsProjectInfoService.queryById(vo.getThirdUnitProjectId());
            if (thirdUnitsProjectInfoVo != null) {
                vo.setThirdUnitProjectName(thirdUnitsProjectInfoVo.getProjectName());
                vo.setThirdUnitName(thirdUnitsProjectInfoVo.getThirdUnitName());
            }
        }
    }

    private LambdaQueryWrapper<ThirdUnitsServiceRecord> buildQueryWrapper(ThirdUnitsServiceRecordBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ThirdUnitsServiceRecord> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(ThirdUnitsServiceRecord::getId);
        lqw.eq(bo.getThirdUnitProjectId() != null, ThirdUnitsServiceRecord::getThirdUnitProjectId, bo.getThirdUnitProjectId());
        lqw.eq(bo.getThirdUnitId() != null, ThirdUnitsServiceRecord::getThirdUnitId, bo.getThirdUnitId());
        lqw.like(StringUtils.isNotBlank(bo.getServiceName()), ThirdUnitsServiceRecord::getServiceName, bo.getServiceName());
        lqw.eq(StringUtils.isNotBlank(bo.getServiceContent()), ThirdUnitsServiceRecord::getServiceContent, bo.getServiceContent());
        lqw.eq(bo.getServiceStartDate() != null, ThirdUnitsServiceRecord::getServiceStartDate, bo.getServiceStartDate());
        lqw.eq(bo.getServiceEndDate() != null, ThirdUnitsServiceRecord::getServiceEndDate, bo.getServiceEndDate());
        lqw.eq(StringUtils.isNotBlank(bo.getAttachment()), ThirdUnitsServiceRecord::getAttachment, bo.getAttachment());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), ThirdUnitsServiceRecord::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增第三方单位服务记录登记
     *
     * @param bo 第三方单位服务记录登记
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(ThirdUnitsServiceRecordBo bo) {
        ThirdUnitsServiceRecord add = MapstructUtils.convert(bo, ThirdUnitsServiceRecord.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改第三方单位服务记录登记
     *
     * @param bo 第三方单位服务记录登记
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(ThirdUnitsServiceRecordBo bo) {
        ThirdUnitsServiceRecord update = MapstructUtils.convert(bo, ThirdUnitsServiceRecord.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ThirdUnitsServiceRecord entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除第三方单位服务记录登记信息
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
