package org.dromara.openapi.convert;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.dromara.openapi.domain.dto.AlarmVideoAlarmRecordSyncDto;
import org.dromara.domain.AlarmVideoAlarmRecord;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AlarmVideoAlarmRecordSyncMapper {

    AlarmVideoAlarmRecord toEntity(AlarmVideoAlarmRecordSyncDto dto);

    AlarmVideoAlarmRecordSyncDto toDto(AlarmVideoAlarmRecord entity);
}
