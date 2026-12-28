package org.dromara.openapi.convert;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.dromara.openapi.domain.dto.BasePublicPipeInspectionSyncDto;
import org.dromara.domain.BasePublicPipeInspection;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BasePublicPipeInspectionSyncMapper {

    BasePublicPipeInspection toEntity(BasePublicPipeInspectionSyncDto dto);

    BasePublicPipeInspectionSyncDto toDto(BasePublicPipeInspection entity);
}
