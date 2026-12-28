package org.dromara.openapi.convert;

import org.dromara.domain.ThreeInputTaskCheckScore;
import org.dromara.openapi.domain.dto.ThreeInputTaskCheckScoreSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 三录入-检查项评分细则信息 同步转换器
 */
@Mapper(componentModel = "spring")
public interface ThreeInputTaskCheckScoreSyncMapper {

    ThreeInputTaskCheckScoreSyncMapper INSTANCE = Mappers.getMapper(ThreeInputTaskCheckScoreSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    ThreeInputTaskCheckScore toEntity(ThreeInputTaskCheckScoreSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    ThreeInputTaskCheckScoreSyncDto toDto(ThreeInputTaskCheckScore entity);
}
