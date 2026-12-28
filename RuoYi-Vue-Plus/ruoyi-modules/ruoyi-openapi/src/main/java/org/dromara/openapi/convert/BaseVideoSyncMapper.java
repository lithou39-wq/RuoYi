package org.dromara.openapi.convert;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.dromara.openapi.domain.dto.BaseVideoSyncDto;
import org.dromara.domain.BaseVideo;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BaseVideoSyncMapper {

    BaseVideo toEntity(BaseVideoSyncDto dto);

    BaseVideoSyncDto toDto(BaseVideo entity);
}
