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
import org.dromara.domain.bo.EmeEmeTeamBo;
import org.dromara.domain.vo.EmeEmeTeamVo;
import org.dromara.domain.EmeEmeTeam;
import org.dromara.mapper.EmeEmeTeamMapper;
import org.dromara.service.IEmeEmeTeamService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 应急救援队伍Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class EmeEmeTeamServiceImpl implements IEmeEmeTeamService {

    private final EmeEmeTeamMapper baseMapper;

    /**
     * 查询应急救援队伍
     *
     * @param id 主键
     * @return 应急救援队伍
     */
    @Override
    public EmeEmeTeamVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询应急救援队伍列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 应急救援队伍分页列表
     */
    @Override
    public TableDataInfo<EmeEmeTeamVo> queryPageList(EmeEmeTeamBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EmeEmeTeam> lqw = buildQueryWrapper(bo);
        Page<EmeEmeTeamVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的应急救援队伍列表
     *
     * @param bo 查询条件
     * @return 应急救援队伍列表
     */
    @Override
    public List<EmeEmeTeamVo> queryList(EmeEmeTeamBo bo) {
        LambdaQueryWrapper<EmeEmeTeam> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<EmeEmeTeam> buildQueryWrapper(EmeEmeTeamBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EmeEmeTeam> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(EmeEmeTeam::getId);
        lqw.eq(StringUtils.isNotBlank(bo.getAreaCode()), EmeEmeTeam::getAreaCode, bo.getAreaCode());
        lqw.eq(StringUtils.isNotBlank(bo.getUnitCode()), EmeEmeTeam::getUnitCode, bo.getUnitCode());
        lqw.like(StringUtils.isNotBlank(bo.getUnitName()), EmeEmeTeam::getUnitName, bo.getUnitName());
        lqw.eq(bo.getUnitType() != null, EmeEmeTeam::getUnitType, bo.getUnitType());
        lqw.eq(bo.getUnitSize() != null, EmeEmeTeam::getUnitSize, bo.getUnitSize());
        lqw.eq(bo.getGoodAccidentType() != null, EmeEmeTeam::getGoodAccidentType, bo.getGoodAccidentType());
        lqw.eq(bo.getStandardLevel() != null, EmeEmeTeam::getStandardLevel, bo.getStandardLevel());
        lqw.eq(bo.getEstablishDate() != null, EmeEmeTeam::getEstablishDate, bo.getEstablishDate());
        lqw.eq(StringUtils.isNotBlank(bo.getDutyTel()), EmeEmeTeam::getDutyTel, bo.getDutyTel());
        lqw.eq(bo.getTotal() != null, EmeEmeTeam::getTotal, bo.getTotal());
        lqw.like(bo.getLeader() != null, EmeEmeTeam::getLeader, bo.getLeader());
        lqw.eq(StringUtils.isNotBlank(bo.getLeaderTel()), EmeEmeTeam::getLeaderTel, bo.getLeaderTel());
        lqw.eq(StringUtils.isNotBlank(bo.getAddress()), EmeEmeTeam::getAddress, bo.getAddress());
        lqw.eq(StringUtils.isNotBlank(bo.getMainEquipment()), EmeEmeTeam::getMainEquipment, bo.getMainEquipment());
        lqw.eq(StringUtils.isNotBlank(bo.getSpecialtyDescription()), EmeEmeTeam::getSpecialtyDescription, bo.getSpecialtyDescription());
        lqw.eq(StringUtils.isNotBlank(bo.getRescueExperience()), EmeEmeTeam::getRescueExperience, bo.getRescueExperience());
        lqw.eq(StringUtils.isNotBlank(bo.getGeo()), EmeEmeTeam::getGeo, bo.getGeo());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), EmeEmeTeam::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增应急救援队伍
     *
     * @param bo 应急救援队伍
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EmeEmeTeamBo bo) {
        EmeEmeTeam add = MapstructUtils.convert(bo, EmeEmeTeam.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改应急救援队伍
     *
     * @param bo 应急救援队伍
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EmeEmeTeamBo bo) {
        EmeEmeTeam update = MapstructUtils.convert(bo, EmeEmeTeam.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EmeEmeTeam entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除应急救援队伍信息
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
