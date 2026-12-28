package org.dromara.openapi.convert;

import org.dromara.domain.EmeEmeShelter;
import org.dromara.openapi.domain.dto.EmeEmeShelterSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 应急避难场所 同步转换器
 */
@Mapper(componentModel = "spring")
public interface EmeEmeShelterSyncMapper {

    EmeEmeShelterSyncMapper INSTANCE = Mappers.getMapper(EmeEmeShelterSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    EmeEmeShelter toEntity(EmeEmeShelterSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    EmeEmeShelterSyncDto toDto(EmeEmeShelter entity);
}
