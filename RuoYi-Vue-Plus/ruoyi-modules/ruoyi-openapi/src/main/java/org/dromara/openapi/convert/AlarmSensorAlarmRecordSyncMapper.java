package org.dromara.openapi.convert;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.dromara.openapi.domain.dto.AlarmSensorAlarmRecordSyncDto;
import org.dromara.domain.AlarmSensorAlarmRecord;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AlarmSensorAlarmRecordSyncMapper {

    AlarmSensorAlarmRecord toEntity(AlarmSensorAlarmRecordSyncDto dto);

    AlarmSensorAlarmRecordSyncDto toDto(AlarmSensorAlarmRecord entity);
}
