package org.dromara.openapi.convert;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.dromara.openapi.domain.dto.BasePersonRecordSyncDto;
import org.dromara.domain.BasePersonRecord;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface BasePersonRecordSyncMapper {

    BasePersonRecord toEntity(BasePersonRecordSyncDto dto);

    BasePersonRecordSyncDto toDto(BasePersonRecord entity);
}
