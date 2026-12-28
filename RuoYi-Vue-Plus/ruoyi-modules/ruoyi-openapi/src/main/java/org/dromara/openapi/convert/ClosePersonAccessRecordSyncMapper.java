package org.dromara.openapi.convert;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.dromara.openapi.domain.dto.ClosePersonAccessRecordSyncDto;
import org.dromara.domain.ClosePersonAccessRecord;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ClosePersonAccessRecordSyncMapper {

    ClosePersonAccessRecord toEntity(ClosePersonAccessRecordSyncDto dto);

    ClosePersonAccessRecordSyncDto toDto(ClosePersonAccessRecord entity);
}
