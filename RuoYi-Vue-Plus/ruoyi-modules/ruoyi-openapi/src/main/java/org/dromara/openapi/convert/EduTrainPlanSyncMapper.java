package org.dromara.openapi.convert;

import org.dromara.domain.EduTrainPlan;
import org.dromara.openapi.domain.dto.EduTrainPlanSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.factory.Mappers;

/**
 * EduTrainPlan 同步转换器
 */
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface EduTrainPlanSyncMapper {

    EduTrainPlanSyncMapper INSTANCE = Mappers.getMapper(EduTrainPlanSyncMapper.class);

    EduTrainPlan toEntity(EduTrainPlanSyncDto dto);

    EduTrainPlanSyncDto toDto(EduTrainPlan entity);
}
