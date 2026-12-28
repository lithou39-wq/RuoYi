package org.dromara.openapi.convert;

import org.dromara.domain.PrevKnowCard;
import org.dromara.openapi.domain.dto.PrevKnowCardSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 应知卡 同步转换器
 */
@Mapper(componentModel = "spring")
public interface PrevKnowCardSyncMapper {

    PrevKnowCardSyncMapper INSTANCE = Mappers.getMapper(PrevKnowCardSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    PrevKnowCard toEntity(PrevKnowCardSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    PrevKnowCardSyncDto toDto(PrevKnowCard entity);
}
