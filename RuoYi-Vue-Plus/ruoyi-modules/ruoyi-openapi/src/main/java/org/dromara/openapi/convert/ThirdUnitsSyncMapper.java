package org.dromara.openapi.convert;

import org.dromara.domain.ThirdUnits;
import org.dromara.openapi.domain.dto.ThirdUnitsSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 第三方单位 同步转换器
 */
@Mapper(componentModel = "spring")
public interface ThirdUnitsSyncMapper {

    ThirdUnitsSyncMapper INSTANCE = Mappers.getMapper(ThirdUnitsSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    ThirdUnits toEntity(ThirdUnitsSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    ThirdUnitsSyncDto toDto(ThirdUnits entity);
}
