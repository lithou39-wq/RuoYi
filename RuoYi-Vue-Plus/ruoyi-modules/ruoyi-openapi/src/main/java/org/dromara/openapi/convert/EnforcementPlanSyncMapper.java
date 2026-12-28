package org.dromara.openapi.convert;

import org.dromara.domain.EnforcementPlan;
import org.dromara.openapi.domain.dto.EnforcementPlanSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 执法检查计划 同步转换器
 */
@Mapper(componentModel = "spring")
public interface EnforcementPlanSyncMapper {

    EnforcementPlanSyncMapper INSTANCE = Mappers.getMapper(EnforcementPlanSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    EnforcementPlan toEntity(EnforcementPlanSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    EnforcementPlanSyncDto toDto(EnforcementPlan entity);
}
