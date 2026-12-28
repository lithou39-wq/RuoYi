package org.dromara.openapi.convert;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.dromara.openapi.domain.dto.AlarmDealAlarmRecordSyncDto;
import org.dromara.domain.AlarmDealAlarmRecord;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AlarmDealAlarmRecordSyncMapper {

    AlarmDealAlarmRecord toEntity(AlarmDealAlarmRecordSyncDto dto);

    AlarmDealAlarmRecordSyncDto toDto(AlarmDealAlarmRecord entity);
}
