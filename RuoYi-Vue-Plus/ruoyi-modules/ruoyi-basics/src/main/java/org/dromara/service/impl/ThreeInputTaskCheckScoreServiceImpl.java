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
import org.dromara.domain.bo.ThreeInputTaskCheckScoreBo;
import org.dromara.domain.vo.ThreeInputTaskCheckScoreVo;
import org.dromara.domain.vo.ThreeInputTaskCheckItemVo;
import org.dromara.domain.ThreeInputTaskCheckScore;
import org.dromara.mapper.ThreeInputTaskCheckScoreMapper;
import org.dromara.mapper.ThreeInputTaskCheckItemMapper;
import org.dromara.service.IThreeInputTaskCheckScoreService;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 三录入-检查项评分细则信息Service业务层处理
 *
 * @author Lion Li
 * @date 2026-05-05
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class ThreeInputTaskCheckScoreServiceImpl implements IThreeInputTaskCheckScoreService {

    private final ThreeInputTaskCheckScoreMapper baseMapper;
    private final ThreeInputTaskCheckItemMapper threeInputTaskCheckItemMapper;

    /**
     * 查询三录入-检查项评分细则信息
     *
     * @param id 主键
     * @return 三录入-检查项评分细则信息
     */
    @Override
    public ThreeInputTaskCheckScoreVo queryById(Long id){
        ThreeInputTaskCheckScoreVo vo = baseMapper.selectVoById(id);
        if (vo != null) {
            fillExtraFieldsBatch(Collections.singletonList(vo));
        }
        return vo;
    }

    /**
     * 分页查询三录入-检查项评分细则信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 三录入-检查项评分细则信息分页列表
     */
    @Override
    public TableDataInfo<ThreeInputTaskCheckScoreVo> queryPageList(ThreeInputTaskCheckScoreBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ThreeInputTaskCheckScore> lqw = buildQueryWrapper(bo);
        Page<ThreeInputTaskCheckScoreVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        fillExtraFieldsBatch(result.getRecords());
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的三录入-检查项评分细则信息列表
     *
     * @param bo 查询条件
     * @return 三录入-检查项评分细则信息列表
     */
    @Override
    public List<ThreeInputTaskCheckScoreVo> queryList(ThreeInputTaskCheckScoreBo bo) {
        LambdaQueryWrapper<ThreeInputTaskCheckScore> lqw = buildQueryWrapper(bo);
        List<ThreeInputTaskCheckScoreVo> list = baseMapper.selectVoList(lqw);
        fillExtraFieldsBatch(list);
        return list;
    }

    private LambdaQueryWrapper<ThreeInputTaskCheckScore> buildQueryWrapper(ThreeInputTaskCheckScoreBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ThreeInputTaskCheckScore> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(ThreeInputTaskCheckScore::getId);
        lqw.eq(StringUtils.isNotBlank(bo.getScoreId()), ThreeInputTaskCheckScore::getScoreId, bo.getScoreId());
        lqw.eq(bo.getTaskId() != null, ThreeInputTaskCheckScore::getTaskId, bo.getTaskId());
        lqw.eq(bo.getCheckItemId() != null, ThreeInputTaskCheckScore::getCheckItemId, bo.getCheckItemId());
        lqw.eq(bo.getIsReject() != null, ThreeInputTaskCheckScore::getIsReject, bo.getIsReject());
        lqw.eq(bo.getDeductPoint() != null, ThreeInputTaskCheckScore::getDeductPoint, bo.getDeductPoint());
        lqw.eq(StringUtils.isNotBlank(bo.getDeductiIlustrate()), ThreeInputTaskCheckScore::getDeductiIlustrate, bo.getDeductiIlustrate());
        lqw.eq(StringUtils.isNotBlank(bo.getCheckBasis()), ThreeInputTaskCheckScore::getCheckBasis, bo.getCheckBasis());
        lqw.eq(StringUtils.isNotBlank(bo.getApplicablePlace()), ThreeInputTaskCheckScore::getApplicablePlace, bo.getApplicablePlace());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), ThreeInputTaskCheckScore::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增三录入-检查项评分细则信息
     *
     * @param bo 三录入-检查项评分细则信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(ThreeInputTaskCheckScoreBo bo) {
        ThreeInputTaskCheckScore add = MapstructUtils.convert(bo, ThreeInputTaskCheckScore.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改三录入-检查项评分细则信息
     *
     * @param bo 三录入-检查项评分细则信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(ThreeInputTaskCheckScoreBo bo) {
        ThreeInputTaskCheckScore update = MapstructUtils.convert(bo, ThreeInputTaskCheckScore.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ThreeInputTaskCheckScore entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量填充额外字段（排查项序号）
     */
    private void fillExtraFieldsBatch(List<ThreeInputTaskCheckScoreVo> voList) {
        if (voList == null || voList.isEmpty()) {
            return;
        }
        Set<Long> checkItemIds = new HashSet<>();
        for (ThreeInputTaskCheckScoreVo vo : voList) {
            if (vo.getCheckItemId() != null) {
                checkItemIds.add(vo.getCheckItemId());
            }
        }
        Map<Long, ThreeInputTaskCheckItemVo> checkItemMap = new HashMap<>();
        if (!checkItemIds.isEmpty()) {
            List<ThreeInputTaskCheckItemVo> checkItems = threeInputTaskCheckItemMapper.selectVoByIds(checkItemIds);
            checkItemMap = checkItems.stream().collect(Collectors.toMap(ThreeInputTaskCheckItemVo::getId, Function.identity(), (v1, v2) -> v1));
        }
        for (ThreeInputTaskCheckScoreVo vo : voList) {
            if (vo.getCheckItemId() != null) {
                ThreeInputTaskCheckItemVo checkItemVo = checkItemMap.get(vo.getCheckItemId());
                if (checkItemVo != null) {
                    vo.setCheckName(checkItemVo.getCheckName());
                }
            }
        }
    }

    /**
     * 校验并批量删除三录入-检查项评分细则信息信息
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
