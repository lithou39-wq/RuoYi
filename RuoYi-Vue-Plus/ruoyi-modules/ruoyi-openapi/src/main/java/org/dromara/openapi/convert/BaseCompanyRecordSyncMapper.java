package org.dromara.openapi.convert;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.dromara.openapi.domain.dto.BaseCompanyRecordSyncDto;
import org.dromara.domain.BaseCompanyRecord;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BaseCompanyRecordSyncMapper {

    BaseCompanyRecord toEntity(BaseCompanyRecordSyncDto dto);

    BaseCompanyRecordSyncDto toDto(BaseCompanyRecord entity);
}
