package org.dromara.openapi.convert;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.dromara.openapi.domain.dto.BaseDeviceMaintenanceInfoSyncDto;
import org.dromara.domain.BaseDeviceMaintenanceInfo;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BaseDeviceMaintenanceInfoSyncMapper {

    BaseDeviceMaintenanceInfo toEntity(BaseDeviceMaintenanceInfoSyncDto dto);

    BaseDeviceMaintenanceInfoSyncDto toDto(BaseDeviceMaintenanceInfo entity);
}
