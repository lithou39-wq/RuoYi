package org.dromara.openapi.convert;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.dromara.openapi.domain.dto.BaseTankAreaSyncDto;
import org.dromara.domain.BaseTankArea;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BaseTankAreaSyncMapper {

    BaseTankArea toEntity(BaseTankAreaSyncDto dto);

    BaseTankAreaSyncDto toDto(BaseTankArea entity);
}
