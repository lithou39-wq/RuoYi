package org.dromara.openapi.convert;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.dromara.openapi.domain.dto.PlsZoneAlarmSyncDto;
import org.dromara.domain.PlsZoneAlarm;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PlsZoneAlarmSyncMapper {

    PlsZoneAlarm toEntity(PlsZoneAlarmSyncDto dto);

    PlsZoneAlarmSyncDto toDto(PlsZoneAlarm entity);
}
