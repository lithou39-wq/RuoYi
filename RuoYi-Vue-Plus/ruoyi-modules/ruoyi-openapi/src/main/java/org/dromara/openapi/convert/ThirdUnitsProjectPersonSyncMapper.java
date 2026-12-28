package org.dromara.openapi.convert;

import org.dromara.domain.ThirdUnitsProjectPerson;
import org.dromara.openapi.domain.dto.ThirdUnitsProjectPersonSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 第三方单位项目人员 同步转换器
 */
@Mapper(componentModel = "spring")
public interface ThirdUnitsProjectPersonSyncMapper {

    ThirdUnitsProjectPersonSyncMapper INSTANCE = Mappers.getMapper(ThirdUnitsProjectPersonSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    ThirdUnitsProjectPerson toEntity(ThirdUnitsProjectPersonSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    ThirdUnitsProjectPersonSyncDto toDto(ThirdUnitsProjectPerson entity);
}
