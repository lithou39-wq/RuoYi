package org.dromara.openapi.convert;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.dromara.openapi.domain.dto.BaseDangerEvaluationSyncDto;
import org.dromara.domain.BaseDangerEvaluation;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BaseDangerEvaluationSyncMapper {

    BaseDangerEvaluation toEntity(BaseDangerEvaluationSyncDto dto);

    BaseDangerEvaluationSyncDto toDto(BaseDangerEvaluation entity);
}
