package org.dromara.openapi.convert;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.dromara.openapi.domain.dto.BaseDeviceStartStopInfoSyncDto;
import org.dromara.domain.BaseDeviceStartStopInfo;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BaseDeviceStartStopInfoSyncMapper {

    BaseDeviceStartStopInfo toEntity(BaseDeviceStartStopInfoSyncDto dto);

    BaseDeviceStartStopInfoSyncDto toDto(BaseDeviceStartStopInfo entity);
}
