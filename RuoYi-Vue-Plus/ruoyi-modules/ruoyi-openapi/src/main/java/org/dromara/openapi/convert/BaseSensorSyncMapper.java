package org.dromara.openapi.convert;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.dromara.openapi.domain.dto.BaseSensorSyncDto;
import org.dromara.domain.BaseSensor;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BaseSensorSyncMapper {

    BaseSensor toEntity(BaseSensorSyncDto dto);

    BaseSensorSyncDto toDto(BaseSensor entity);
}
