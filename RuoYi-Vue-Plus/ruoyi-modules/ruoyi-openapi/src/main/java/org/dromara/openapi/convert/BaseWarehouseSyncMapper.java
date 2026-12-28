package org.dromara.openapi.convert;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.dromara.openapi.domain.dto.BaseWarehouseSyncDto;
import org.dromara.domain.BaseWarehouse;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BaseWarehouseSyncMapper {

    BaseWarehouse toEntity(BaseWarehouseSyncDto dto);

    BaseWarehouseSyncDto toDto(BaseWarehouse entity);
}
