package org.dromara.openapi.convert;

import org.dromara.domain.EmeEmePlanInfo;
import org.dromara.openapi.domain.dto.EmeEmePlanInfoSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 应急预案管理 同步转换器
 */
@Mapper(componentModel = "spring")
public interface EmeEmePlanInfoSyncMapper {

    EmeEmePlanInfoSyncMapper INSTANCE = Mappers.getMapper(EmeEmePlanInfoSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    EmeEmePlanInfo toEntity(EmeEmePlanInfoSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    EmeEmePlanInfoSyncDto toDto(EmeEmePlanInfo entity);
}
