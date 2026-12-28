package org.dromara.openapi.convert;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.dromara.openapi.domain.dto.BasePublicPipelineSyncDto;
import org.dromara.domain.BasePublicPipeline;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BasePublicPipelineSyncMapper {

    BasePublicPipeline toEntity(BasePublicPipelineSyncDto dto);

    BasePublicPipelineSyncDto toDto(BasePublicPipeline entity);
}
