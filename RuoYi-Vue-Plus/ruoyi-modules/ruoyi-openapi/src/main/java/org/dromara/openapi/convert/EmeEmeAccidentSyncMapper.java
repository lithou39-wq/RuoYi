package org.dromara.openapi.convert;

import org.dromara.domain.EmeEmeAccident;
import org.dromara.openapi.domain.dto.EmeEmeAccidentSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 事故事件信息 同步转换器
 */
@Mapper(componentModel = "spring")
public interface EmeEmeAccidentSyncMapper {

    EmeEmeAccidentSyncMapper INSTANCE = Mappers.getMapper(EmeEmeAccidentSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    EmeEmeAccident toEntity(EmeEmeAccidentSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    EmeEmeAccidentSyncDto toDto(EmeEmeAccident entity);
}
