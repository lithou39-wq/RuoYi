package org.dromara.openapi.convert;

import org.dromara.domain.ThreeInputTask;
import org.dromara.openapi.domain.dto.ThreeInputTaskSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 三录入-检查任务 同步转换器
 */
@Mapper(componentModel = "spring")
public interface ThreeInputTaskSyncMapper {

    ThreeInputTaskSyncMapper INSTANCE = Mappers.getMapper(ThreeInputTaskSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    ThreeInputTask toEntity(ThreeInputTaskSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    ThreeInputTaskSyncDto toDto(ThreeInputTask entity);
}
