package org.dromara.service.impl;

import cn.hutool.core.collection.CollUtil;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.domain.BaseVideo;
import org.dromara.mapper.BaseVideoMapper;
import org.springframework.stereotype.Service;
import org.dromara.domain.bo.AlarmVideoAlarmRecordBo;
import org.dromara.domain.vo.AlarmVideoAlarmRecordVo;
import org.dromara.domain.AlarmVideoAlarmRecord;
import org.dromara.mapper.AlarmVideoAlarmRecordMapper;
import org.dromara.service.IAlarmVideoAlarmRecordService;

import java.util.List;
import java.util.Map;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 视频报警记录Service业务层处理
 *
 * @author Lion Li
 * @date 2026-05-20
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class AlarmVideoAlarmRecordServiceImpl implements IAlarmVideoAlarmRecordService {

    private final AlarmVideoAlarmRecordMapper baseMapper;
    private final BaseVideoMapper baseVideoMapper;

    /**
     * 查询视频报警记录
     *
     * @param id 主键
     * @return 视频报警记录
     */
    @Override
    public AlarmVideoAlarmRecordVo queryById(Long id){
        AlarmVideoAlarmRecordVo vo = baseMapper.selectVoById(id);
        fillExtraFields(vo);
        return vo;
    }

    /**
     * 分页查询视频报警记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 视频报警记录分页列表
     */
    @Override
    public TableDataInfo<AlarmVideoAlarmRecordVo> queryPageList(AlarmVideoAlarmRecordBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<AlarmVideoAlarmRecord> lqw = buildQueryWrapper(bo);
        Page<AlarmVideoAlarmRecordVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        fillExtraFields(result.getRecords());
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的视频报警记录列表
     *
     * @param bo 查询条件
     * @return 视频报警记录列表
     */
    @Override
    public List<AlarmVideoAlarmRecordVo> queryList(AlarmVideoAlarmRecordBo bo) {
        LambdaQueryWrapper<AlarmVideoAlarmRecord> lqw = buildQueryWrapper(bo);
        List<AlarmVideoAlarmRecordVo> list = baseMapper.selectVoList(lqw);
        fillExtraFields(list);
        return list;
    }

    private void fillExtraFields(Collection<AlarmVideoAlarmRecordVo> vos) {
        if (CollUtil.isEmpty(vos)) {
            return;
        }
        Set<Long> videoIds = vos.stream()
            .map(AlarmVideoAlarmRecordVo::getVideoId)
            .filter(Objects::nonNull)
            .collect(Collectors.toSet());
        if (CollUtil.isEmpty(videoIds)) {
            return;
        }
        Map<Long, String> videoMap = baseVideoMapper.selectList(
            Wrappers.lambdaQuery(BaseVideo.class).in(BaseVideo::getId, videoIds)
        ).stream().collect(Collectors.toMap(BaseVideo::getId, BaseVideo::getVideoName, (k1, k2) -> k1));
        for (AlarmVideoAlarmRecordVo vo : vos) {
            if (vo.getVideoId() != null) {
                vo.setVideoName(videoMap.get(vo.getVideoId()));
            }
        }
    }

    private void fillExtraFields(AlarmVideoAlarmRecordVo vo) {
        if (vo != null) {
            fillExtraFields(Collections.singletonList(vo));
        }
    }

    private LambdaQueryWrapper<AlarmVideoAlarmRecord> buildQueryWrapper(AlarmVideoAlarmRecordBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<AlarmVideoAlarmRecord> lqw = Wrappers.lambdaQuery();
        lqw.orderByDesc(AlarmVideoAlarmRecord::getCreateTime);
        lqw.eq(bo.getVideoId() != null, AlarmVideoAlarmRecord::getVideoId, bo.getVideoId());
        lqw.eq(StringUtils.isNotBlank(bo.getVideoCode()), AlarmVideoAlarmRecord::getVideoCode, bo.getVideoCode());
        lqw.eq(bo.getAlarmType() != null, AlarmVideoAlarmRecord::getAlarmType, bo.getAlarmType());
        lqw.eq(bo.getAlarmStatus() != null, AlarmVideoAlarmRecord::getAlarmStatus, bo.getAlarmStatus());
        lqw.eq(bo.getDealStatus() != null, AlarmVideoAlarmRecord::getDealStatus, bo.getDealStatus());
        lqw.eq(bo.getAlarmStartTime() != null, AlarmVideoAlarmRecord::getAlarmStartTime, bo.getAlarmStartTime());
        lqw.eq(bo.getAlarmEndTime() != null, AlarmVideoAlarmRecord::getAlarmEndTime, bo.getAlarmEndTime());
        lqw.eq(StringUtils.isNotBlank(bo.getAlarmImg()), AlarmVideoAlarmRecord::getAlarmImg, bo.getAlarmImg());
        lqw.eq(StringUtils.isNotBlank(bo.getSignImg()), AlarmVideoAlarmRecord::getSignImg, bo.getSignImg());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), AlarmVideoAlarmRecord::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增视频报警记录
     *
     * @param bo 视频报警记录
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(AlarmVideoAlarmRecordBo bo) {
        AlarmVideoAlarmRecord add = MapstructUtils.convert(bo, AlarmVideoAlarmRecord.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改视频报警记录
     *
     * @param bo 视频报警记录
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(AlarmVideoAlarmRecordBo bo) {
        AlarmVideoAlarmRecord update = MapstructUtils.convert(bo, AlarmVideoAlarmRecord.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(AlarmVideoAlarmRecord entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除视频报警记录信息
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
