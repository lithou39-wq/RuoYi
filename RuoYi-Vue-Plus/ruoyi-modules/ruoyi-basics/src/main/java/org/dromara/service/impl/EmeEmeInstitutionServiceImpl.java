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
import org.dromara.domain.EmeEmeInstitution;
import org.dromara.domain.bo.EmeEmeInstitutionBo;
import org.springframework.stereotype.Service;
import org.dromara.domain.vo.EmeEmeInstitutionVo;
import org.dromara.mapper.EmeEmeInstitutionMapper;
import org.dromara.service.IEmeEmeInstitutionService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 应急机构Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class EmeEmeInstitutionServiceImpl implements IEmeEmeInstitutionService {

    private final EmeEmeInstitutionMapper baseMapper;

    /**
     * 查询应急机构
     *
     * @param id 主键
     * @return 应急机构
     */
    @Override
    public EmeEmeInstitutionVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询应急机构列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 应急机构分页列表
     */
    @Override
    public TableDataInfo<EmeEmeInstitutionVo> queryPageList(EmeEmeInstitutionBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EmeEmeInstitution> lqw = buildQueryWrapper(bo);
        Page<EmeEmeInstitutionVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的应急机构列表
     *
     * @param bo 查询条件
     * @return 应急机构列表
     */
    @Override
    public List<EmeEmeInstitutionVo> queryList(EmeEmeInstitutionBo bo) {
        LambdaQueryWrapper<EmeEmeInstitution> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<EmeEmeInstitution> buildQueryWrapper(EmeEmeInstitutionBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EmeEmeInstitution> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(EmeEmeInstitution::getId);
        lqw.like(StringUtils.isNotBlank(bo.getInstitutionName()), EmeEmeInstitution::getInstitutionName, bo.getInstitutionName());
        lqw.eq(bo.getType() != null, EmeEmeInstitution::getType, bo.getType());
        lqw.eq(bo.getLeve() != null, EmeEmeInstitution::getLeve, bo.getLeve());
        lqw.eq(StringUtils.isNotBlank(bo.getLeader()), EmeEmeInstitution::getLeader, bo.getLeader());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), EmeEmeInstitution::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增应急机构
     *
     * @param bo 应急机构
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EmeEmeInstitutionBo bo) {
        EmeEmeInstitution add = MapstructUtils.convert(bo, EmeEmeInstitution.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改应急机构
     *
     * @param bo 应急机构
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EmeEmeInstitutionBo bo) {
        EmeEmeInstitution update = MapstructUtils.convert(bo, EmeEmeInstitution.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EmeEmeInstitution entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除应急机构信息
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
