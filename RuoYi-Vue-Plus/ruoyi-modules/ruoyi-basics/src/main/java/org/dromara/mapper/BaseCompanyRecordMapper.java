package org.dromara.mapper;


import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.dromara.common.mybatis.annotation.DataColumn;
import org.dromara.common.mybatis.annotation.DataPermission;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.domain.BaseCompanyRecord;
import org.dromara.domain.vo.BaseCompanyRecordVo;

/**
 * 企业信息Mapper接口
 *
 * @author xuxioashuo
 * @date 2026-04-10
 */
public interface BaseCompanyRecordMapper extends BaseMapperPlus<BaseCompanyRecord, BaseCompanyRecordVo> {

}
