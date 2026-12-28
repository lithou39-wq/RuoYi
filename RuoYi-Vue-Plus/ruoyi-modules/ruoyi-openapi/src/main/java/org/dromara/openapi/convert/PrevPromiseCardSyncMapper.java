package org.dromara.openapi.convert;

import org.dromara.domain.PrevPromiseCard;
import org.dromara.openapi.domain.dto.PrevPromiseCardSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 三卡信息-承诺卡 同步转换器
 */
@Mapper(componentModel = "spring")
public interface PrevPromiseCardSyncMapper {

    PrevPromiseCardSyncMapper INSTANCE = Mappers.getMapper(PrevPromiseCardSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    PrevPromiseCard toEntity(PrevPromiseCardSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    PrevPromiseCardSyncDto toDto(PrevPromiseCard entity);
}
