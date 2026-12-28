package org.dromara.openapi.convert;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.dromara.openapi.domain.dto.BaseCompanyProjectRecordSyncDto;
import org.dromara.domain.BaseCompanyProjectRecord;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BaseCompanyProjectRecordSyncMapper {

    BaseCompanyProjectRecord toEntity(BaseCompanyProjectRecordSyncDto dto);

    BaseCompanyProjectRecordSyncDto toDto(BaseCompanyProjectRecord entity);
}
