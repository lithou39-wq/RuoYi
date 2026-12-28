package org.dromara.openapi.convert;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.dromara.openapi.domain.dto.BasePublicPipeSyncDto;
import org.dromara.domain.BasePublicPipe;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BasePublicPipeSyncMapper {

    BasePublicPipe toEntity(BasePublicPipeSyncDto dto);

    BasePublicPipeSyncDto toDto(BasePublicPipe entity);
}
