package org.dromara.openapi.convert;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.dromara.openapi.domain.dto.BasePublicPipeframeSyncDto;
import org.dromara.domain.BasePublicPipeframe;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BasePublicPipeframeSyncMapper {

    BasePublicPipeframe toEntity(BasePublicPipeframeSyncDto dto);

    BasePublicPipeframeSyncDto toDto(BasePublicPipeframe entity);
}
