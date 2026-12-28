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
import org.dromara.domain.bo.BaseDutyPersonBo;
import org.dromara.domain.vo.BaseDutyPersonVo;
import org.dromara.domain.BaseDutyPerson;
import org.dromara.mapper.BaseDutyPersonMapper;
import org.dromara.service.IBaseDutyPersonService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 值班人员Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class BaseDutyPersonServiceImpl implements IBaseDutyPersonService {

    private final BaseDutyPersonMapper baseMapper;

    /**
     * 查询值班人员
     *
     * @param id 主键
     * @return 值班人员
     */
    @Override
    public BaseDutyPersonVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询值班人员列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 值班人员分页列表
     */
    @Override
    public TableDataInfo<BaseDutyPersonVo> queryPageList(BaseDutyPersonBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<BaseDutyPerson> lqw = buildQueryWrapper(bo);
        Page<BaseDutyPersonVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的值班人员列表
     *
     * @param bo 查询条件
     * @return 值班人员列表
     */
    @Override
    public List<BaseDutyPersonVo> queryList(BaseDutyPersonBo bo) {
        LambdaQueryWrapper<BaseDutyPerson> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<BaseDutyPerson> buildQueryWrapper(BaseDutyPersonBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<BaseDutyPerson> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(BaseDutyPerson::getId);
        lqw.eq(bo.getDutyId() != null, BaseDutyPerson::getDutyId, bo.getDutyId());
        lqw.eq(bo.getPersonType() != null, BaseDutyPerson::getPersonType, bo.getPersonType());
        lqw.eq(bo.getPersonId() != null, BaseDutyPerson::getPersonId, bo.getPersonId());
        lqw.like(StringUtils.isNotBlank(bo.getPersonName()), BaseDutyPerson::getPersonName, bo.getPersonName());
        lqw.eq(StringUtils.isNotBlank(bo.getPersonTel()), BaseDutyPerson::getPersonTel, bo.getPersonTel());
        lqw.eq(StringUtils.isNotBlank(bo.getPersonDept()), BaseDutyPerson::getPersonDept, bo.getPersonDept());
        lqw.eq(StringUtils.isNotBlank(bo.getPersonPost()), BaseDutyPerson::getPersonPost, bo.getPersonPost());
        lqw.eq(bo.getDeptId() != null, BaseDutyPerson::getDeptId, bo.getDeptId());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), BaseDutyPerson::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增值班人员
     *
     * @param bo 值班人员
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(BaseDutyPersonBo bo) {
        BaseDutyPerson add = MapstructUtils.convert(bo, BaseDutyPerson.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改值班人员
     *
     * @param bo 值班人员
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(BaseDutyPersonBo bo) {
        BaseDutyPerson update = MapstructUtils.convert(bo, BaseDutyPerson.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(BaseDutyPerson entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除值班人员信息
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
