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
import org.dromara.domain.vo.BaseDangerVo;
import org.dromara.domain.vo.ThirdUnitsVo;
import org.springframework.stereotype.Service;
import org.dromara.domain.bo.ThirdUnitsBlacklistBo;
import org.dromara.domain.vo.ThirdUnitsBlacklistVo;
import org.dromara.domain.ThirdUnitsBlacklist;
import org.dromara.mapper.ThirdUnitsBlacklistMapper;
import org.dromara.service.IThirdUnitsBlacklistService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 黑名单管理Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class ThirdUnitsBlacklistServiceImpl implements IThirdUnitsBlacklistService {

    private final ThirdUnitsBlacklistMapper baseMapper;
    private final ThirdUnitsServiceImpl thirdUnitsService;
    /**
     * 查询黑名单管理
     *
     * @param id 主键
     * @return 黑名单管理
     */
    @Override
    public ThirdUnitsBlacklistVo queryById(Long id){
        ThirdUnitsBlacklistVo thirdUnitsBlacklistVo = baseMapper.selectVoById(id);
        fillExtraFields(thirdUnitsBlacklistVo);
        return thirdUnitsBlacklistVo;
    }

    /**
     * 分页查询黑名单管理列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 黑名单管理分页列表
     */
    @Override
    public TableDataInfo<ThirdUnitsBlacklistVo> queryPageList(ThirdUnitsBlacklistBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ThirdUnitsBlacklist> lqw = buildQueryWrapper(bo);
        Page<ThirdUnitsBlacklistVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        result.getRecords().forEach(this::fillExtraFields);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的黑名单管理列表
     *
     * @param bo 查询条件
     * @return 黑名单管理列表
     */
    @Override
    public List<ThirdUnitsBlacklistVo> queryList(ThirdUnitsBlacklistBo bo) {
        LambdaQueryWrapper<ThirdUnitsBlacklist> lqw = buildQueryWrapper(bo);
        List<ThirdUnitsBlacklistVo> list = baseMapper.selectVoList(lqw);
        list.forEach(this::fillExtraFields);
        return list;
    }

    /**
     * 填充额外字段
     */
    private void fillExtraFields(ThirdUnitsBlacklistVo vo) {
        if (vo == null) {
            return;
        }
        if (vo.getThirdUnitId() != null) {
            ThirdUnitsVo thirdUnitsVo = thirdUnitsService.queryById(vo.getThirdUnitId());
            if (thirdUnitsVo != null) {
                vo.setThirdUnitName(thirdUnitsVo.getUnitName());
            }
        }
    }

    private LambdaQueryWrapper<ThirdUnitsBlacklist> buildQueryWrapper(ThirdUnitsBlacklistBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ThirdUnitsBlacklist> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(ThirdUnitsBlacklist::getId);
        lqw.eq(bo.getThirdUnitId() != null, ThirdUnitsBlacklist::getThirdUnitId, bo.getThirdUnitId());
        lqw.eq(StringUtils.isNotBlank(bo.getThirdUnitCode()), ThirdUnitsBlacklist::getThirdUnitCode, bo.getThirdUnitCode());
        lqw.eq(StringUtils.isNotBlank(bo.getBlackCause()), ThirdUnitsBlacklist::getBlackCause, bo.getBlackCause());
        lqw.eq(bo.getBlackListStart() != null, ThirdUnitsBlacklist::getBlackListStart, bo.getBlackListStart());
        lqw.eq(bo.getBlackListEnd() != null, ThirdUnitsBlacklist::getBlackListEnd, bo.getBlackListEnd());
        lqw.eq(bo.getBlackStatus() != null, ThirdUnitsBlacklist::getBlackStatus, bo.getBlackStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getExpirationRecovery()), ThirdUnitsBlacklist::getExpirationRecovery, bo.getExpirationRecovery());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), ThirdUnitsBlacklist::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增黑名单管理
     *
     * @param bo 黑名单管理
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(ThirdUnitsBlacklistBo bo) {
        ThirdUnitsBlacklist add = MapstructUtils.convert(bo, ThirdUnitsBlacklist.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改黑名单管理
     *
     * @param bo 黑名单管理
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(ThirdUnitsBlacklistBo bo) {
        ThirdUnitsBlacklist update = MapstructUtils.convert(bo, ThirdUnitsBlacklist.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ThirdUnitsBlacklist entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除黑名单管理信息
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
