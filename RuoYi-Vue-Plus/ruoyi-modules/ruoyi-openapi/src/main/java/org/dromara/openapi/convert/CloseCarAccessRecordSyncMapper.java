package org.dromara.openapi.convert;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.dromara.openapi.domain.dto.CloseCarAccessRecordSyncDto;
import org.dromara.domain.CloseCarAccessRecord;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CloseCarAccessRecordSyncMapper {

    CloseCarAccessRecord toEntity(CloseCarAccessRecordSyncDto dto);

    CloseCarAccessRecordSyncDto toDto(CloseCarAccessRecord entity);
}
