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
import org.dromara.domain.bo.EmeEmeExpertBo;
import org.dromara.domain.vo.EmeEmeExpertVo;
import org.dromara.domain.EmeEmeExpert;
import org.dromara.mapper.EmeEmeExpertMapper;
import org.dromara.service.IEmeEmeExpertService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 应急专家Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class EmeEmeExpertServiceImpl implements IEmeEmeExpertService {

    private final EmeEmeExpertMapper baseMapper;

    /**
     * 查询应急专家
     *
     * @param id 主键
     * @return 应急专家
     */
    @Override
    public EmeEmeExpertVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询应急专家列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 应急专家分页列表
     */
    @Override
    public TableDataInfo<EmeEmeExpertVo> queryPageList(EmeEmeExpertBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EmeEmeExpert> lqw = buildQueryWrapper(bo);
        Page<EmeEmeExpertVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的应急专家列表
     *
     * @param bo 查询条件
     * @return 应急专家列表
     */
    @Override
    public List<EmeEmeExpertVo> queryList(EmeEmeExpertBo bo) {
        LambdaQueryWrapper<EmeEmeExpert> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<EmeEmeExpert> buildQueryWrapper(EmeEmeExpertBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EmeEmeExpert> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(EmeEmeExpert::getId);
        lqw.eq(StringUtils.isNotBlank(bo.getExpertCode()), EmeEmeExpert::getExpertCode, bo.getExpertCode());
        lqw.like(StringUtils.isNotBlank(bo.getExpertName()), EmeEmeExpert::getExpertName, bo.getExpertName());
        lqw.eq(StringUtils.isNotBlank(bo.getAreaCode()), EmeEmeExpert::getAreaCode, bo.getAreaCode());
        lqw.eq(bo.getGender() != null, EmeEmeExpert::getGender, bo.getGender());
        lqw.eq(StringUtils.isNotBlank(bo.getIdCard()), EmeEmeExpert::getIdCard, bo.getIdCard());
        lqw.eq(bo.getBirthDate() != null, EmeEmeExpert::getBirthDate, bo.getBirthDate());
        lqw.eq(bo.getDegree() != null, EmeEmeExpert::getDegree, bo.getDegree());
        lqw.eq(bo.getExpertType() != null, EmeEmeExpert::getExpertType, bo.getExpertType());
        lqw.eq(bo.getExportLevel() != null, EmeEmeExpert::getExportLevel, bo.getExportLevel());
        lqw.eq(bo.getGoodAccidentType() != null, EmeEmeExpert::getGoodAccidentType, bo.getGoodAccidentType());
        lqw.eq(bo.getGoodWorkType() != null, EmeEmeExpert::getGoodWorkType, bo.getGoodWorkType());
        lqw.eq(StringUtils.isNotBlank(bo.getMajor()), EmeEmeExpert::getMajor, bo.getMajor());
        lqw.eq(bo.getTitle() != null, EmeEmeExpert::getTitle, bo.getTitle());
        lqw.eq(StringUtils.isNotBlank(bo.getPhone()), EmeEmeExpert::getPhone, bo.getPhone());
        lqw.eq(StringUtils.isNotBlank(bo.getEmail()), EmeEmeExpert::getEmail, bo.getEmail());
        lqw.eq(StringUtils.isNotBlank(bo.getExperience()), EmeEmeExpert::getExperience, bo.getExperience());
        lqw.eq(StringUtils.isNotBlank(bo.getGeo()), EmeEmeExpert::getGeo, bo.getGeo());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), EmeEmeExpert::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增应急专家
     *
     * @param bo 应急专家
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EmeEmeExpertBo bo) {
        EmeEmeExpert add = MapstructUtils.convert(bo, EmeEmeExpert.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改应急专家
     *
     * @param bo 应急专家
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EmeEmeExpertBo bo) {
        EmeEmeExpert update = MapstructUtils.convert(bo, EmeEmeExpert.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EmeEmeExpert entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除应急专家信息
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
