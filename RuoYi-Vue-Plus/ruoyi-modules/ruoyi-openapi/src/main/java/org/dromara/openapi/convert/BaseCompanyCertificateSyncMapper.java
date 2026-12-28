package org.dromara.openapi.convert;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.dromara.openapi.domain.dto.BaseCompanyCertificateSyncDto;
import org.dromara.domain.BaseCompanyCertificate;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BaseCompanyCertificateSyncMapper {

    BaseCompanyCertificate toEntity(BaseCompanyCertificateSyncDto dto);

    BaseCompanyCertificateSyncDto toDto(BaseCompanyCertificate entity);
}
