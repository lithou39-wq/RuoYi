package org.dromara.openapi.convert;

import org.dromara.domain.EnforcementPersonnel;
import org.dromara.openapi.domain.dto.EnforcementPersonnelSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 执法人员 同步转换器
 */
@Mapper(componentModel = "spring")
public interface EnforcementPersonnelSyncMapper {

    EnforcementPersonnelSyncMapper INSTANCE = Mappers.getMapper(EnforcementPersonnelSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    EnforcementPersonnel toEntity(EnforcementPersonnelSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    EnforcementPersonnelSyncDto toDto(EnforcementPersonnel entity);
}
