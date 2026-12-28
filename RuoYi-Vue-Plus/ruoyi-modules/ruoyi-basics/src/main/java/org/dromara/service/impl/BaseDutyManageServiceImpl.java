package org.dromara.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.BeanUtils;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.service.DeptService;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.domain.BaseDutyPerson;
import org.dromara.domain.bo.BaseDutyPersonBo;
import org.dromara.domain.vo.BaseDutyManageExcelVo;
import org.dromara.mapper.BaseDutyPersonMapper;
import org.springframework.stereotype.Service;
import org.dromara.domain.bo.BaseDutyManageBo;
import org.dromara.domain.vo.BaseDutyManageVo;
import org.dromara.domain.BaseDutyManage;
import org.dromara.mapper.BaseDutyManageMapper;
import org.dromara.service.IBaseDutyManageService;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 值班管理Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class BaseDutyManageServiceImpl implements IBaseDutyManageService {

    private final BaseDutyManageMapper baseMapper;
    private final BaseDutyPersonServiceImpl baseDutyPersonService;
    private final BaseDutyPersonMapper baseDutyPersonMapper;
    private final DeptService deptService;
    /**
     * 查询值班管理
     *
     * @param id 主键
     * @return 值班管理
     */
    @Override
    public BaseDutyManageVo queryById(Long id){
        BaseDutyManageVo baseDutyManageVo = baseMapper.selectVoById(id);
        fillExtraFields(baseDutyManageVo);
        return baseDutyManageVo;
    }

    /**
     * 分页查询值班管理列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 值班管理分页列表
     */
    @Override
    public TableDataInfo<BaseDutyManageVo> queryPageList(BaseDutyManageBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<BaseDutyManage> lqw = buildQueryWrapper(bo);
        lqw.orderByDesc(BaseDutyManage::getDutyDate);
        Page<BaseDutyManageVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        result.getRecords().forEach(this::fillExtraFields);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的值班管理列表
     *
     * @param bo 查询条件
     * @return 值班管理列表
     */
    @Override
    public List<BaseDutyManageVo> queryList(BaseDutyManageBo bo) {
        LambdaQueryWrapper<BaseDutyManage> lqw = buildQueryWrapper(bo);
        List<BaseDutyManageVo> list = baseMapper.selectVoList(lqw);
        list.forEach(this::fillExtraFields);
        return list;
    }

    /**
     * 填充额外字段
     */
    private void fillExtraFields(BaseDutyManageVo vo) {
        if (vo == null) {
            return;
        }
        if (vo.getDeptId() != null) {
            String s = deptService.selectDeptNameByIds(vo.getDeptId().toString());
            vo.setDeptName(s);
        }
        LambdaQueryWrapper<BaseDutyPerson> baseDutyPersonLambdaQueryWrapper = new QueryWrapper<BaseDutyPerson>().lambda();
        baseDutyPersonLambdaQueryWrapper.eq(BaseDutyPerson::getDutyId, vo.getId());
        List<BaseDutyPerson> baseDutyPeople = baseDutyPersonMapper.selectList(baseDutyPersonLambdaQueryWrapper);
        if (baseDutyPeople.size() > 0) {
            StringBuilder personName = new StringBuilder();
            for (BaseDutyPerson baseDutyPerson : baseDutyPeople) {
                personName.append(baseDutyPerson.getPersonName()).append(",");
            }
            vo.setPersonName(personName.substring(0, personName.length() - 1));
            vo.setPersonList(baseDutyPeople);
        }
    }

    private LambdaQueryWrapper<BaseDutyManage> buildQueryWrapper(BaseDutyManageBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<BaseDutyManage> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(BaseDutyManage::getId);
        lqw.eq(bo.getDutyDate() != null, BaseDutyManage::getDutyDate, bo.getDutyDate());
        lqw.eq(bo.getDutyNum() != null, BaseDutyManage::getDutyNum, bo.getDutyNum());
        lqw.eq(bo.getStartTime() != null, BaseDutyManage::getStartTime, bo.getStartTime());
        lqw.eq(bo.getEndTime() != null, BaseDutyManage::getEndTime, bo.getEndTime());
        lqw.eq(bo.getWeek() != null, BaseDutyManage::getWeek, bo.getWeek());
        lqw.eq(bo.getDeptId() != null, BaseDutyManage::getDeptId, bo.getDeptId());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), BaseDutyManage::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增值班管理
     *
     * @param bo 值班管理
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(BaseDutyManageBo bo) {
        BaseDutyManage add = MapstructUtils.convert(bo, BaseDutyManage.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
            for (BaseDutyPersonBo baseDutyPersonBo : bo.getPersonBoList()) {
                baseDutyPersonBo.setDutyId(add.getId());
                baseDutyPersonService.insertByBo(baseDutyPersonBo);
            }
        }
        return flag;
    }

    /**
     * 修改值班管理
     *
     * @param bo 值班管理
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(BaseDutyManageBo bo) {
        BaseDutyManage update = MapstructUtils.convert(bo, BaseDutyManage.class);
        validEntityBeforeSave(update);
        LambdaQueryWrapper<BaseDutyPerson> baseDutyPersonLambdaQueryWrapper = new QueryWrapper<BaseDutyPerson>().lambda();
        baseDutyPersonLambdaQueryWrapper.eq(BaseDutyPerson::getDutyId, update.getId());
        baseDutyPersonMapper.delete(baseDutyPersonLambdaQueryWrapper);
        for (BaseDutyPersonBo baseDutyPersonBo : bo.getPersonBoList()) {
            baseDutyPersonBo.setDutyId(update.getId());
            baseDutyPersonService.insertByBo(baseDutyPersonBo);
        }
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(BaseDutyManage entity){
        LambdaQueryWrapper<BaseDutyManage> lambda = new QueryWrapper<BaseDutyManage>().lambda();
        lambda.eq(BaseDutyManage::getDutyDate, entity.getDutyDate());
        lambda.eq(BaseDutyManage::getDutyNum, entity.getDutyNum());
        if(entity.getId() != null){
            lambda.ne(BaseDutyManage::getId, entity.getId());
        }
        List<BaseDutyManageVo> baseDutyManageVos = baseMapper.selectVoList(lambda);
        if(baseDutyManageVos.size() > 0){
            throw new ServiceException("新增失败:值班班次重复");
        }
    }

    /**
     * 校验并批量删除值班管理信息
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

    @Override
    public List<BaseDutyManageExcelVo> queryListExport(BaseDutyManageBo bo) {
        List<BaseDutyManageVo> baseDutyManageVos = queryList(bo);
        ArrayList<BaseDutyManageExcelVo> objects = new ArrayList<>();
        for (BaseDutyManageVo baseDutyManageVo : baseDutyManageVos) {
            for (BaseDutyPerson baseDutyPerson : baseDutyManageVo.getPersonList()) {
                BaseDutyManageExcelVo baseDutyManageExcelVo = new BaseDutyManageExcelVo();
                BeanUtil.copyProperties(baseDutyManageVo, baseDutyManageExcelVo);
                BeanUtil.copyProperties(baseDutyPerson, baseDutyManageExcelVo);
                objects.add(baseDutyManageExcelVo);
            }
        }
        return objects;
    }
}
