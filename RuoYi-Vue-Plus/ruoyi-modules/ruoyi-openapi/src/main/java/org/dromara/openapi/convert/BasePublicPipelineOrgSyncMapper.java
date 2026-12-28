package org.dromara.openapi.convert;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.dromara.openapi.domain.dto.BasePublicPipelineOrgSyncDto;
import org.dromara.domain.BasePublicPipelineOrg;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BasePublicPipelineOrgSyncMapper {

    BasePublicPipelineOrg toEntity(BasePublicPipelineOrgSyncDto dto);

    BasePublicPipelineOrgSyncDto toDto(BasePublicPipelineOrg entity);
}
