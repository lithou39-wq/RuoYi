package org.dromara.service.impl;

import org.dromara.common.core.service.DeptService;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.domain.vo.BaseDangerVo;
import org.dromara.domain.vo.BaseSensorVo;
import org.springframework.stereotype.Service;
import org.dromara.domain.bo.BaseVideoBo;
import org.dromara.domain.vo.BaseVideoVo;
import org.dromara.domain.BaseVideo;
import org.dromara.mapper.BaseVideoMapper;
import org.dromara.service.IBaseVideoService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 视频监控设备信息Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-18
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class BaseVideoServiceImpl implements IBaseVideoService {

    private final BaseVideoMapper baseMapper;
    private final DeptService deptService;
    private final BaseDangerServiceImpl baseDangerService;

    /**
     * 查询视频监控设备信息
     *
     * @param id 主键
     * @return 视频监控设备信息
     */
    @Override
    public BaseVideoVo queryById(Long id){
        BaseVideoVo baseVideoVo = baseMapper.selectVoById(id);
        fillExtraFields(baseVideoVo);
        return baseVideoVo;
    }

    /**
     * 分页查询视频监控设备信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 视频监控设备信息分页列表
     */
    @Override
    public TableDataInfo<BaseVideoVo> queryPageList(BaseVideoBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<BaseVideo> lqw = buildQueryWrapper(bo);
        Page<BaseVideoVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        result.getRecords().forEach(this::fillExtraFields);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的视频监控设备信息列表
     *
     * @param bo 查询条件
     * @return 视频监控设备信息列表
     */
    @Override
    public List<BaseVideoVo> queryList(BaseVideoBo bo) {
        LambdaQueryWrapper<BaseVideo> lqw = buildQueryWrapper(bo);
        List<BaseVideoVo> list = baseMapper.selectVoList(lqw);
        list.forEach(this::fillExtraFields);
        return list;
    }

    private LambdaQueryWrapper<BaseVideo> buildQueryWrapper(BaseVideoBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<BaseVideo> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(BaseVideo::getId);
        lqw.like(StringUtils.isNotBlank(bo.getVideoName()), BaseVideo::getVideoName, bo.getVideoName());
        lqw.eq(StringUtils.isNotBlank(bo.getVideoCode()), BaseVideo::getVideoCode, bo.getVideoCode());
        lqw.eq(bo.getPoiType() != null, BaseVideo::getPoiType, bo.getPoiType());
        lqw.eq(bo.getPoiId() != null, BaseVideo::getPoiId, bo.getPoiId());
        lqw.like(StringUtils.isNotBlank(bo.getPoiName()), BaseVideo::getPoiName, bo.getPoiName());
        lqw.eq(bo.getVideoType() != null, BaseVideo::getVideoType, bo.getVideoType());
        lqw.eq(StringUtils.isNotBlank(bo.getPicturePixel()), BaseVideo::getPicturePixel, bo.getPicturePixel());
        lqw.eq(StringUtils.isNotBlank(bo.getResolutionRatio()), BaseVideo::getResolutionRatio, bo.getResolutionRatio());
        lqw.eq(StringUtils.isNotBlank(bo.getDistributionControlArea()), BaseVideo::getDistributionControlArea, bo.getDistributionControlArea());
        lqw.eq(StringUtils.isNotBlank(bo.getManufacturer()), BaseVideo::getManufacturer, bo.getManufacturer());
        lqw.eq(StringUtils.isNotBlank(bo.getMainTechnicalParameters()), BaseVideo::getMainTechnicalParameters, bo.getMainTechnicalParameters());
        lqw.eq(StringUtils.isNotBlank(bo.getVideoIpAddr()), BaseVideo::getVideoIpAddr, bo.getVideoIpAddr());
        lqw.eq(StringUtils.isNotBlank(bo.getServerAddr()), BaseVideo::getServerAddr, bo.getServerAddr());
        lqw.eq(StringUtils.isNotBlank(bo.getNvrAddr()), BaseVideo::getNvrAddr, bo.getNvrAddr());
        lqw.eq(bo.getSignalTypes() != null, BaseVideo::getSignalTypes, bo.getSignalTypes());
        lqw.eq(bo.getHighDefinition() != null, BaseVideo::getHighDefinition, bo.getHighDefinition());
        lqw.eq(StringUtils.isNotBlank(bo.getChannelNo()), BaseVideo::getChannelNo, bo.getChannelNo());
        lqw.eq(bo.getOnLine() != null, BaseVideo::getOnLine, bo.getOnLine());
        lqw.eq(StringUtils.isNotBlank(bo.getGeo()), BaseVideo::getGeo, bo.getGeo());
        lqw.eq(bo.getDeptId() != null, BaseVideo::getDeptId, bo.getDeptId());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), BaseVideo::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 填充额外字段
     */
    private void fillExtraFields(BaseVideoVo vo) {
        if (vo == null) {
            return;
        }
        if (vo.getDeptId() != null) {
            String s = deptService.selectDeptNameByIds(vo.getDeptId().toString());
            vo.setDeptName(s);
        }
        if (vo.getDangerId() != null) {
            BaseDangerVo baseDangerVo = baseDangerService.queryById(vo.getDangerId());
            if (baseDangerVo != null) {
                vo.setHazardName(baseDangerVo.getHazardName());
            }
        }
    }

    /**
     * 新增视频监控设备信息
     *
     * @param bo 视频监控设备信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(BaseVideoBo bo) {
        BaseVideo add = MapstructUtils.convert(bo, BaseVideo.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改视频监控设备信息
     *
     * @param bo 视频监控设备信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(BaseVideoBo bo) {
        BaseVideo update = MapstructUtils.convert(bo, BaseVideo.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(BaseVideo entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除视频监控设备信息信息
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
