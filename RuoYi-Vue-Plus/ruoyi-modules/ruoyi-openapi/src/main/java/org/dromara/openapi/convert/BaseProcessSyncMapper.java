package org.dromara.openapi.convert;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.dromara.openapi.domain.dto.BaseProcessSyncDto;
import org.dromara.domain.BaseProcess;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BaseProcessSyncMapper {

    BaseProcess toEntity(BaseProcessSyncDto dto);

    BaseProcessSyncDto toDto(BaseProcess entity);
}
