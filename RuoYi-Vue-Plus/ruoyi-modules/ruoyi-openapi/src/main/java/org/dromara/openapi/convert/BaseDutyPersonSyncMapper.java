package org.dromara.openapi.convert;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.dromara.openapi.domain.dto.BaseDutyPersonSyncDto;
import org.dromara.domain.BaseDutyPerson;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BaseDutyPersonSyncMapper {

    BaseDutyPerson toEntity(BaseDutyPersonSyncDto dto);

    BaseDutyPersonSyncDto toDto(BaseDutyPerson entity);
}
