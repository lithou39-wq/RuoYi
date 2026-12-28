package org.dromara.service;

import org.dromara.domain.vo.BaseSdsVo;
import org.dromara.domain.bo.BaseSdsBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 重点监管化学品信息Service接口
 *
 * @author xuxiaoshuo
 * @date 2026-04-13
 */
public interface IBaseSdsService {

    /**
     * 查询重点监管化学品信息
     *
     * @param id 主键
     * @return 重点监管化学品信息
     */
    BaseSdsVo queryById(Long id);

    /**
     * 分页查询重点监管化学品信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 重点监管化学品信息分页列表
     */
    TableDataInfo<BaseSdsVo> queryPageList(BaseSdsBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的重点监管化学品信息列表
     *
     * @param bo 查询条件
     * @return 重点监管化学品信息列表
     */
    List<BaseSdsVo> queryList(BaseSdsBo bo);

    /**
     * 新增重点监管化学品信息
     *
     * @param bo 重点监管化学品信息
     * @return 是否新增成功
     */
    Boolean insertByBo(BaseSdsBo bo);

    /**
     * 修改重点监管化学品信息
     *
     * @param bo 重点监管化学品信息
     * @return 是否修改成功
     */
    Boolean updateByBo(BaseSdsBo bo);

    /**
     * 校验并批量删除重点监管化学品信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
