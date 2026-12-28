package org.dromara.openapi.convert;

import org.dromara.domain.PlsZoneInfo;
import org.dromara.openapi.domain.dto.PlsZoneInfoSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 区域边界信息 同步转换器
 */
@Mapper(componentModel = "spring")
public interface PlsZoneInfoSyncMapper {

    PlsZoneInfoSyncMapper INSTANCE = Mappers.getMapper(PlsZoneInfoSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    PlsZoneInfo toEntity(PlsZoneInfoSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    PlsZoneInfoSyncDto toDto(PlsZoneInfo entity);
}
