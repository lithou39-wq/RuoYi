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
import org.dromara.domain.bo.ParkBanBo;
import org.dromara.domain.vo.ParkBanVo;
import org.dromara.domain.ParkBan;
import org.dromara.mapper.ParkBanMapper;
import org.dromara.service.IParkBanService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 禁限控目录Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-18
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class ParkBanServiceImpl implements IParkBanService {

    private final ParkBanMapper baseMapper;

    /**
     * 查询禁限控目录
     *
     * @param id 主键
     * @return 禁限控目录
     */
    @Override
    public ParkBanVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询禁限控目录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 禁限控目录分页列表
     */
    @Override
    public TableDataInfo<ParkBanVo> queryPageList(ParkBanBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ParkBan> lqw = buildQueryWrapper(bo);
        Page<ParkBanVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的禁限控目录列表
     *
     * @param bo 查询条件
     * @return 禁限控目录列表
     */
    @Override
    public List<ParkBanVo> queryList(ParkBanBo bo) {
        LambdaQueryWrapper<ParkBan> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ParkBan> buildQueryWrapper(ParkBanBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ParkBan> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(ParkBan::getId);
        lqw.like(StringUtils.isNotBlank(bo.getProductName()), ParkBan::getProductName, bo.getProductName());
        lqw.eq(StringUtils.isNotBlank(bo.getProductAlias()), ParkBan::getProductAlias, bo.getProductAlias());
        lqw.eq(bo.getProductType() != null, ParkBan::getProductType, bo.getProductType());
        lqw.eq(StringUtils.isNotBlank(bo.getCatalogType()), ParkBan::getCatalogType, bo.getCatalogType());
        lqw.eq(StringUtils.isNotBlank(bo.getDescription()), ParkBan::getDescription, bo.getDescription());
        lqw.eq(StringUtils.isNotBlank(bo.getAttachment()), ParkBan::getAttachment, bo.getAttachment());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), ParkBan::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增禁限控目录
     *
     * @param bo 禁限控目录
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(ParkBanBo bo) {
        ParkBan add = MapstructUtils.convert(bo, ParkBan.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改禁限控目录
     *
     * @param bo 禁限控目录
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(ParkBanBo bo) {
        ParkBan update = MapstructUtils.convert(bo, ParkBan.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ParkBan entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除禁限控目录信息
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
