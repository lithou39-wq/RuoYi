package org.dromara.openapi.convert;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.dromara.openapi.domain.dto.PlsPersonAlarmSyncDto;
import org.dromara.domain.PlsPersonAlarm;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PlsPersonAlarmSyncMapper {

    PlsPersonAlarm toEntity(PlsPersonAlarmSyncDto dto);

    PlsPersonAlarmSyncDto toDto(PlsPersonAlarm entity);
}
