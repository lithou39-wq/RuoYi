package org.dromara.openapi.convert;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.dromara.openapi.domain.dto.BaseCompanyPromiseSyncDto;
import org.dromara.domain.BaseCompanyPromise;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BaseCompanyPromiseSyncMapper {

    BaseCompanyPromise toEntity(BaseCompanyPromiseSyncDto dto);

    BaseCompanyPromiseSyncDto toDto(BaseCompanyPromise entity);
}
