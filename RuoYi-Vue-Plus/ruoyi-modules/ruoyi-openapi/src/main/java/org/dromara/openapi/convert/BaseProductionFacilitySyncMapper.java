package org.dromara.openapi.convert;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.dromara.openapi.domain.dto.BaseProductionFacilitySyncDto;
import org.dromara.domain.BaseProductionFacility;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BaseProductionFacilitySyncMapper {

    BaseProductionFacility toEntity(BaseProductionFacilitySyncDto dto);

    BaseProductionFacilitySyncDto toDto(BaseProductionFacility entity);
}
