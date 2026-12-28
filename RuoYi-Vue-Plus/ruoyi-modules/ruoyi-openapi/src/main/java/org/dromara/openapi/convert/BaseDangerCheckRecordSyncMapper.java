package org.dromara.openapi.convert;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.dromara.openapi.domain.dto.BaseDangerCheckRecordSyncDto;
import org.dromara.domain.BaseDangerCheckRecord;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BaseDangerCheckRecordSyncMapper {

    BaseDangerCheckRecord toEntity(BaseDangerCheckRecordSyncDto dto);

    BaseDangerCheckRecordSyncDto toDto(BaseDangerCheckRecord entity);
}
