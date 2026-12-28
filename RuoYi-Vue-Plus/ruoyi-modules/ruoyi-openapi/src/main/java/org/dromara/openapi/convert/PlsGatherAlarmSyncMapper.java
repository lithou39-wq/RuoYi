package org.dromara.openapi.convert;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.dromara.openapi.domain.dto.PlsGatherAlarmSyncDto;
import org.dromara.domain.PlsGatherAlarm;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PlsGatherAlarmSyncMapper {

    PlsGatherAlarm toEntity(PlsGatherAlarmSyncDto dto);

    PlsGatherAlarmSyncDto toDto(PlsGatherAlarm entity);
}
