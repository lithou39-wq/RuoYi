package org.dromara.openapi.convert;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.dromara.openapi.domain.dto.BasePersonCertificateSyncDto;
import org.dromara.domain.BasePersonCertificate;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BasePersonCertificateSyncMapper {

    BasePersonCertificate toEntity(BasePersonCertificateSyncDto dto);

    BasePersonCertificateSyncDto toDto(BasePersonCertificate entity);
}
