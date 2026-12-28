package org.dromara.openapi.convert;

import org.dromara.domain.EmeEmeMaterial;
import org.dromara.openapi.domain.dto.EmeEmeMaterialSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 应急物资信息 同步转换器
 */
@Mapper(componentModel = "spring")
public interface EmeEmeMaterialSyncMapper {

    EmeEmeMaterialSyncMapper INSTANCE = Mappers.getMapper(EmeEmeMaterialSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    EmeEmeMaterial toEntity(EmeEmeMaterialSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    EmeEmeMaterialSyncDto toDto(EmeEmeMaterial entity);
}
