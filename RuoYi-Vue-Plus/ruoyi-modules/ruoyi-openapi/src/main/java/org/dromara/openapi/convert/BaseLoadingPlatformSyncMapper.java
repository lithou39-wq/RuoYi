package org.dromara.openapi.convert;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.dromara.openapi.domain.dto.BaseLoadingPlatformSyncDto;
import org.dromara.domain.BaseLoadingPlatform;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BaseLoadingPlatformSyncMapper {

    BaseLoadingPlatform toEntity(BaseLoadingPlatformSyncDto dto);

    BaseLoadingPlatformSyncDto toDto(BaseLoadingPlatform entity);
}
