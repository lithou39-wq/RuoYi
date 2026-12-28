package org.dromara.openapi.convert;

import org.dromara.domain.ThirdUnitsPerson;
import org.dromara.openapi.domain.dto.ThirdUnitsPersonSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 第三方单位人员 同步转换器
 */
@Mapper(componentModel = "spring")
public interface ThirdUnitsPersonSyncMapper {

    ThirdUnitsPersonSyncMapper INSTANCE = Mappers.getMapper(ThirdUnitsPersonSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    ThirdUnitsPerson toEntity(ThirdUnitsPersonSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    ThirdUnitsPersonSyncDto toDto(ThirdUnitsPerson entity);
}
