package org.dromara.openapi.convert;

import org.dromara.domain.ThirdUnitsProjectSchedule;
import org.dromara.openapi.domain.dto.ThirdUnitsProjectScheduleSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 第三方单位项目进度 同步转换器
 */
@Mapper(componentModel = "spring")
public interface ThirdUnitsProjectScheduleSyncMapper {

    ThirdUnitsProjectScheduleSyncMapper INSTANCE = Mappers.getMapper(ThirdUnitsProjectScheduleSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    ThirdUnitsProjectSchedule toEntity(ThirdUnitsProjectScheduleSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    ThirdUnitsProjectScheduleSyncDto toDto(ThirdUnitsProjectSchedule entity);
}
