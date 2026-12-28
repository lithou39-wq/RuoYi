package org.dromara.openapi.convert;

import org.dromara.domain.BaseDanger;
import org.dromara.openapi.domain.dto.BaseDangerSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

/**
 * 外部企业数据与内部实体转换器
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BaseDangerSyncMapper {

    /**
     * Dto 转 内部Entity
     */
    BaseDanger toEntity(BaseDangerSyncDto dto);
}
