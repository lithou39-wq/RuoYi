package org.dromara.openapi.convert;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.dromara.openapi.domain.dto.BaseDutyManageSyncDto;
import org.dromara.domain.BaseDutyManage;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BaseDutyManageSyncMapper {

    BaseDutyManage toEntity(BaseDutyManageSyncDto dto);

    BaseDutyManageSyncDto toDto(BaseDutyManage entity);
}
