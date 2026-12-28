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
import org.dromara.domain.bo.BasePublicPipeBo;
import org.dromara.domain.vo.BasePublicPipeVo;
import org.dromara.domain.BasePublicPipe;
import org.dromara.mapper.BasePublicPipeMapper;
import org.dromara.service.IBasePublicPipeService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 公共管廊基础信息Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-28
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class BasePublicPipeServiceImpl implements IBasePublicPipeService {

    private final BasePublicPipeMapper baseMapper;

    /**
     * 查询公共管廊基础信息
     *
     * @param id 主键
     * @return 公共管廊基础信息
     */
    @Override
    public BasePublicPipeVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询公共管廊基础信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 公共管廊基础信息分页列表
     */
    @Override
    public TableDataInfo<BasePublicPipeVo> queryPageList(BasePublicPipeBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<BasePublicPipe> lqw = buildQueryWrapper(bo);
        Page<BasePublicPipeVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的公共管廊基础信息列表
     *
     * @param bo 查询条件
     * @return 公共管廊基础信息列表
     */
    @Override
    public List<BasePublicPipeVo> queryList(BasePublicPipeBo bo) {
        LambdaQueryWrapper<BasePublicPipe> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<BasePublicPipe> buildQueryWrapper(BasePublicPipeBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<BasePublicPipe> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(BasePublicPipe::getId);
        lqw.like(StringUtils.isNotBlank(bo.getManageOrgName()), BasePublicPipe::getManageOrgName, bo.getManageOrgName());
        lqw.eq(StringUtils.isNotBlank(bo.getPipeCode()), BasePublicPipe::getPipeCode, bo.getPipeCode());
        lqw.like(StringUtils.isNotBlank(bo.getPipeName()), BasePublicPipe::getPipeName, bo.getPipeName());
        lqw.eq(StringUtils.isNotBlank(bo.getLeader()), BasePublicPipe::getLeader, bo.getLeader());
        lqw.eq(StringUtils.isNotBlank(bo.getLeaderTel()), BasePublicPipe::getLeaderTel, bo.getLeaderTel());
        lqw.eq(bo.getPipeType() != null, BasePublicPipe::getPipeType, bo.getPipeType());
        lqw.eq(bo.getPipeSpaceaddress() != null, BasePublicPipe::getPipeSpaceaddress, bo.getPipeSpaceaddress());
        lqw.eq(bo.getPipePcs() != null, BasePublicPipe::getPipePcs, bo.getPipePcs());
        lqw.eq(bo.getPipeWidth() != null, BasePublicPipe::getPipeWidth, bo.getPipeWidth());
        lqw.eq(bo.getPipeLength() != null, BasePublicPipe::getPipeLength, bo.getPipeLength());
        lqw.eq(bo.getPipeDistance() != null, BasePublicPipe::getPipeDistance, bo.getPipeDistance());
        lqw.eq(StringUtils.isNotBlank(bo.getPipeJunit()), BasePublicPipe::getPipeJunit, bo.getPipeJunit());
        lqw.eq(bo.getPipeUdate() != null, BasePublicPipe::getPipeUdate, bo.getPipeUdate());
        lqw.eq(bo.getPipeState() != null, BasePublicPipe::getPipeState, bo.getPipeState());
        lqw.eq(StringUtils.isNotBlank(bo.getPipeRemarks()), BasePublicPipe::getPipeRemarks, bo.getPipeRemarks());
        lqw.eq(StringUtils.isNotBlank(bo.getPipeInfomation()), BasePublicPipe::getPipeInfomation, bo.getPipeInfomation());
        lqw.eq(StringUtils.isNotBlank(bo.getGeo()), BasePublicPipe::getGeo, bo.getGeo());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), BasePublicPipe::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增公共管廊基础信息
     *
     * @param bo 公共管廊基础信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(BasePublicPipeBo bo) {
        BasePublicPipe add = MapstructUtils.convert(bo, BasePublicPipe.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改公共管廊基础信息
     *
     * @param bo 公共管廊基础信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(BasePublicPipeBo bo) {
        BasePublicPipe update = MapstructUtils.convert(bo, BasePublicPipe.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(BasePublicPipe entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除公共管廊基础信息信息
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
