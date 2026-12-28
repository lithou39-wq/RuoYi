package org.dromara.openapi.convert;

import org.dromara.domain.EmeEmeDrillPlan;
import org.dromara.openapi.domain.dto.EmeEmeDrillPlanSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 应急演练计划信息 同步转换器
 */
@Mapper(componentModel = "spring")
public interface EmeEmeDrillPlanSyncMapper {

    EmeEmeDrillPlanSyncMapper INSTANCE = Mappers.getMapper(EmeEmeDrillPlanSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    EmeEmeDrillPlan toEntity(EmeEmeDrillPlanSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    EmeEmeDrillPlanSyncDto toDto(EmeEmeDrillPlan entity);
}
