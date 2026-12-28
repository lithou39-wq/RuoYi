package org.dromara.openapi.convert;

import org.dromara.domain.EnforcementTrouble;
import org.dromara.openapi.domain.dto.EnforcementTroubleSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 执法检查隐患 同步转换器
 */
@Mapper(componentModel = "spring")
public interface EnforcementTroubleSyncMapper {

    EnforcementTroubleSyncMapper INSTANCE = Mappers.getMapper(EnforcementTroubleSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    EnforcementTrouble toEntity(EnforcementTroubleSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    EnforcementTroubleSyncDto toDto(EnforcementTrouble entity);
}
