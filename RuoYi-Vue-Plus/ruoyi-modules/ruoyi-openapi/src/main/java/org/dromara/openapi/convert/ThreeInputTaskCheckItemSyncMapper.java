package org.dromara.openapi.convert;

import org.dromara.domain.ThreeInputTaskCheckItem;
import org.dromara.openapi.domain.dto.ThreeInputTaskCheckItemSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 三录入-检查项信息 同步转换器
 */
@Mapper(componentModel = "spring")
public interface ThreeInputTaskCheckItemSyncMapper {

    ThreeInputTaskCheckItemSyncMapper INSTANCE = Mappers.getMapper(ThreeInputTaskCheckItemSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    ThreeInputTaskCheckItem toEntity(ThreeInputTaskCheckItemSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    ThreeInputTaskCheckItemSyncDto toDto(ThreeInputTaskCheckItem entity);
}
