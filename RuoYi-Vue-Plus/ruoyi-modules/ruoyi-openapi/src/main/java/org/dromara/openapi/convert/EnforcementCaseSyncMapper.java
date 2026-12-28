package org.dromara.openapi.convert;

import org.dromara.domain.EnforcementCase;
import org.dromara.openapi.domain.dto.EnforcementCaseSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 执法案件管理 同步转换器
 */
@Mapper(componentModel = "spring")
public interface EnforcementCaseSyncMapper {

    EnforcementCaseSyncMapper INSTANCE = Mappers.getMapper(EnforcementCaseSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    EnforcementCase toEntity(EnforcementCaseSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    EnforcementCaseSyncDto toDto(EnforcementCase entity);
}
