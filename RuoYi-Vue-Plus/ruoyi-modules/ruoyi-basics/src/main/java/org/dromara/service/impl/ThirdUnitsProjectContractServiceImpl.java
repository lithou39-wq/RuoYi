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
import org.dromara.domain.vo.ThirdUnitsProjectInfoVo;
import org.dromara.domain.vo.ThirdUnitsVo;
import org.springframework.stereotype.Service;
import org.dromara.domain.bo.ThirdUnitsProjectContractBo;
import org.dromara.domain.vo.ThirdUnitsProjectContractVo;
import org.dromara.domain.ThirdUnitsProjectContract;
import org.dromara.mapper.ThirdUnitsProjectContractMapper;
import org.dromara.service.IThirdUnitsProjectContractService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 第三方单位项目合同Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class ThirdUnitsProjectContractServiceImpl implements IThirdUnitsProjectContractService {

    private final ThirdUnitsProjectContractMapper baseMapper;
    private final ThirdUnitsProjectInfoServiceImpl thirdUnitsProjectInfoService;
    /**
     * 查询第三方单位项目合同
     *
     * @param id 主键
     * @return 第三方单位项目合同
     */
    @Override
    public ThirdUnitsProjectContractVo queryById(Long id){
        ThirdUnitsProjectContractVo thirdUnitsProjectContractVo = baseMapper.selectVoById(id);
        fillExtraFields(thirdUnitsProjectContractVo);
        return thirdUnitsProjectContractVo;
    }

    /**
     * 分页查询第三方单位项目合同列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 第三方单位项目合同分页列表
     */
    @Override
    public TableDataInfo<ThirdUnitsProjectContractVo> queryPageList(ThirdUnitsProjectContractBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ThirdUnitsProjectContract> lqw = buildQueryWrapper(bo);
        Page<ThirdUnitsProjectContractVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        result.getRecords().forEach(this::fillExtraFields);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的第三方单位项目合同列表
     *
     * @param bo 查询条件
     * @return 第三方单位项目合同列表
     */
    @Override
    public List<ThirdUnitsProjectContractVo> queryList(ThirdUnitsProjectContractBo bo) {
        LambdaQueryWrapper<ThirdUnitsProjectContract> lqw = buildQueryWrapper(bo);
        List<ThirdUnitsProjectContractVo> list = baseMapper.selectVoList(lqw);
        list.forEach(this::fillExtraFields);
        return list;
    }

    /**
     * 填充额外字段
     */
    private void fillExtraFields(ThirdUnitsProjectContractVo vo) {
        if (vo == null) {
            return;
        }
        if (vo.getThirdUnitProjectId() != null) {
            ThirdUnitsProjectInfoVo thirdUnitsProjectInfoVo = thirdUnitsProjectInfoService.queryById(vo.getThirdUnitProjectId());
            if (thirdUnitsProjectInfoVo != null) {
                vo.setThirdUnitProjectName(thirdUnitsProjectInfoVo.getProjectName());
            }
        }
    }

    private LambdaQueryWrapper<ThirdUnitsProjectContract> buildQueryWrapper(ThirdUnitsProjectContractBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ThirdUnitsProjectContract> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(ThirdUnitsProjectContract::getId);
        lqw.eq(bo.getThirdUnitProjectId() != null, ThirdUnitsProjectContract::getThirdUnitProjectId, bo.getThirdUnitProjectId());
        lqw.like(StringUtils.isNotBlank(bo.getContractName()), ThirdUnitsProjectContract::getContractName, bo.getContractName());
        lqw.eq(bo.getSginDate() != null, ThirdUnitsProjectContract::getSginDate, bo.getSginDate());
        lqw.eq(StringUtils.isNotBlank(bo.getContractFile()), ThirdUnitsProjectContract::getContractFile, bo.getContractFile());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), ThirdUnitsProjectContract::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增第三方单位项目合同
     *
     * @param bo 第三方单位项目合同
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(ThirdUnitsProjectContractBo bo) {
        ThirdUnitsProjectContract add = MapstructUtils.convert(bo, ThirdUnitsProjectContract.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改第三方单位项目合同
     *
     * @param bo 第三方单位项目合同
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(ThirdUnitsProjectContractBo bo) {
        ThirdUnitsProjectContract update = MapstructUtils.convert(bo, ThirdUnitsProjectContract.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ThirdUnitsProjectContract entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除第三方单位项目合同信息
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
