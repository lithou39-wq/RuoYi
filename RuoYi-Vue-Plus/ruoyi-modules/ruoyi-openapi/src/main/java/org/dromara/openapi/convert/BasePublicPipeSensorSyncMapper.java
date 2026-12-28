package org.dromara.openapi.convert;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.dromara.openapi.domain.dto.BasePublicPipeSensorSyncDto;
import org.dromara.domain.BasePublicPipeSensor;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BasePublicPipeSensorSyncMapper {

    BasePublicPipeSensor toEntity(BasePublicPipeSensorSyncDto dto);

    BasePublicPipeSensorSyncDto toDto(BasePublicPipeSensor entity);
}
