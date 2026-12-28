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
import org.dromara.domain.vo.ThirdUnitsPersonVo;
import org.dromara.domain.vo.ThirdUnitsVo;
import org.springframework.stereotype.Service;
import org.dromara.domain.bo.ThirdUnitsBlacklistPersonBo;
import org.dromara.domain.vo.ThirdUnitsBlacklistPersonVo;
import org.dromara.domain.ThirdUnitsBlacklistPerson;
import org.dromara.mapper.ThirdUnitsBlacklistPersonMapper;
import org.dromara.service.IThirdUnitsBlacklistPersonService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 黑名单管理-人员Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class ThirdUnitsBlacklistPersonServiceImpl implements IThirdUnitsBlacklistPersonService {

    private final ThirdUnitsBlacklistPersonMapper baseMapper;
    private final ThirdUnitsServiceImpl thirdUnitsService;
    private final ThirdUnitsPersonServiceImpl thirdUnitsPersonService;
    /**
     * 查询黑名单管理-人员
     *
     * @param id 主键
     * @return 黑名单管理-人员
     */
    @Override
    public ThirdUnitsBlacklistPersonVo queryById(Long id){
        ThirdUnitsBlacklistPersonVo thirdUnitsBlacklistPersonVo = baseMapper.selectVoById(id);
        fillExtraFields(thirdUnitsBlacklistPersonVo);
        return thirdUnitsBlacklistPersonVo;
    }

    /**
     * 分页查询黑名单管理-人员列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 黑名单管理-人员分页列表
     */
    @Override
    public TableDataInfo<ThirdUnitsBlacklistPersonVo> queryPageList(ThirdUnitsBlacklistPersonBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ThirdUnitsBlacklistPerson> lqw = buildQueryWrapper(bo);
        Page<ThirdUnitsBlacklistPersonVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        result.getRecords().forEach(this::fillExtraFields);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的黑名单管理-人员列表
     *
     * @param bo 查询条件
     * @return 黑名单管理-人员列表
     */
    @Override
    public List<ThirdUnitsBlacklistPersonVo> queryList(ThirdUnitsBlacklistPersonBo bo) {
        LambdaQueryWrapper<ThirdUnitsBlacklistPerson> lqw = buildQueryWrapper(bo);
        List<ThirdUnitsBlacklistPersonVo> list = baseMapper.selectVoList(lqw);
        list.forEach(this::fillExtraFields);
        return list;
    }

    /**
     * 填充额外字段
     */
    private void fillExtraFields(ThirdUnitsBlacklistPersonVo vo) {
        if (vo == null) {
            return;
        }
        if (vo.getThirdUnitId() != null) {
            ThirdUnitsVo thirdUnitsVo = thirdUnitsService.queryById(vo.getThirdUnitId());
            if (thirdUnitsVo != null) {
                vo.setThirdUnitName(thirdUnitsVo.getUnitName());
            }
        }
        if (vo.getThirdUnitPersonId() != null) {
            ThirdUnitsPersonVo thirdUnitsPersonVo = thirdUnitsPersonService.queryById(vo.getThirdUnitPersonId());
            if (thirdUnitsPersonVo != null) {
                vo.setThirdUnitPersonName(thirdUnitsPersonVo.getPersonName());
            }
        }
    }

    private LambdaQueryWrapper<ThirdUnitsBlacklistPerson> buildQueryWrapper(ThirdUnitsBlacklistPersonBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ThirdUnitsBlacklistPerson> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(ThirdUnitsBlacklistPerson::getId);
        lqw.eq(StringUtils.isNotBlank(bo.getBlackCause()), ThirdUnitsBlacklistPerson::getBlackCause, bo.getBlackCause());
        lqw.eq(bo.getThirdUnitId() != null, ThirdUnitsBlacklistPerson::getThirdUnitId, bo.getThirdUnitId());
        lqw.eq(StringUtils.isNotBlank(bo.getThirdUnitCode()), ThirdUnitsBlacklistPerson::getThirdUnitCode, bo.getThirdUnitCode());
        lqw.eq(bo.getThirdUnitPersonId() != null, ThirdUnitsBlacklistPerson::getThirdUnitPersonId, bo.getThirdUnitPersonId());
        lqw.eq(bo.getBlackListStart() != null, ThirdUnitsBlacklistPerson::getBlackListStart, bo.getBlackListStart());
        lqw.eq(bo.getBlackListEnd() != null, ThirdUnitsBlacklistPerson::getBlackListEnd, bo.getBlackListEnd());
        lqw.eq(bo.getBlackStatus() != null, ThirdUnitsBlacklistPerson::getBlackStatus, bo.getBlackStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getExpirationRecovery()), ThirdUnitsBlacklistPerson::getExpirationRecovery, bo.getExpirationRecovery());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), ThirdUnitsBlacklistPerson::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增黑名单管理-人员
     *
     * @param bo 黑名单管理-人员
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(ThirdUnitsBlacklistPersonBo bo) {
        ThirdUnitsBlacklistPerson add = MapstructUtils.convert(bo, ThirdUnitsBlacklistPerson.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改黑名单管理-人员
     *
     * @param bo 黑名单管理-人员
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(ThirdUnitsBlacklistPersonBo bo) {
        ThirdUnitsBlacklistPerson update = MapstructUtils.convert(bo, ThirdUnitsBlacklistPerson.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ThirdUnitsBlacklistPerson entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除黑名单管理-人员信息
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
