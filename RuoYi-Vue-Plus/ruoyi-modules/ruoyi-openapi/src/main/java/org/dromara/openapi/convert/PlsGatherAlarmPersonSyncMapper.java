package org.dromara.openapi.convert;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.dromara.openapi.domain.dto.PlsGatherAlarmPersonSyncDto;
import org.dromara.domain.PlsGatherAlarmPerson;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PlsGatherAlarmPersonSyncMapper {

    PlsGatherAlarmPerson toEntity(PlsGatherAlarmPersonSyncDto dto);

    PlsGatherAlarmPersonSyncDto toDto(PlsGatherAlarmPerson entity);
}
