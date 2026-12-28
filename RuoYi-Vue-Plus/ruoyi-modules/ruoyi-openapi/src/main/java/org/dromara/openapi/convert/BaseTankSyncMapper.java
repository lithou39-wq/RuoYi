package org.dromara.openapi.convert;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.dromara.openapi.domain.dto.BaseTankSyncDto;
import org.dromara.domain.BaseTank;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BaseTankSyncMapper {

    BaseTank toEntity(BaseTankSyncDto dto);

    BaseTankSyncDto toDto(BaseTank entity);
}
