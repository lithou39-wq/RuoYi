package org.dromara.openapi.convert;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.dromara.openapi.domain.dto.BaseDutyRecordSyncDto;
import org.dromara.domain.BaseDutyRecord;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BaseDutyRecordSyncMapper {

    BaseDutyRecord toEntity(BaseDutyRecordSyncDto dto);

    BaseDutyRecordSyncDto toDto(BaseDutyRecord entity);
}
