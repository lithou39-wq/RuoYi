package org.dromara.openapi.convert;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.dromara.openapi.domain.dto.BaseSdsSyncDto;
import org.dromara.domain.BaseSds;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BaseSdsSyncMapper {

    BaseSds toEntity(BaseSdsSyncDto dto);

    BaseSdsSyncDto toDto(BaseSds entity);
}
