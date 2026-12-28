package org.dromara.openapi.convert;

import org.dromara.domain.PrevOperationEffect;
import org.dromara.openapi.domain.dto.PrevOperationEffectSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 双重预防机制运行效果得分 同步转换器
 */
@Mapper(componentModel = "spring")
public interface PrevOperationEffectSyncMapper {

    PrevOperationEffectSyncMapper INSTANCE = Mappers.getMapper(PrevOperationEffectSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    PrevOperationEffect toEntity(PrevOperationEffectSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    PrevOperationEffectSyncDto toDto(PrevOperationEffect entity);
}
