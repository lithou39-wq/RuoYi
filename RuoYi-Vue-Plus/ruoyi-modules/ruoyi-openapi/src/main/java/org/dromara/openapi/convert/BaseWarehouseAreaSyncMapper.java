package org.dromara.openapi.convert;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.dromara.openapi.domain.dto.BaseWarehouseAreaSyncDto;
import org.dromara.domain.BaseWarehouseArea;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BaseWarehouseAreaSyncMapper {

    BaseWarehouseArea toEntity(BaseWarehouseAreaSyncDto dto);

    BaseWarehouseAreaSyncDto toDto(BaseWarehouseArea entity);
}
