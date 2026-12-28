package org.dromara.openapi.convert;

import org.dromara.domain.PrevEmergencyCard;
import org.dromara.openapi.domain.dto.PrevEmergencyCardSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 应急卡 同步转换器
 */
@Mapper(componentModel = "spring")
public interface PrevEmergencyCardSyncMapper {

    PrevEmergencyCardSyncMapper INSTANCE = Mappers.getMapper(PrevEmergencyCardSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    PrevEmergencyCard toEntity(PrevEmergencyCardSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    PrevEmergencyCardSyncDto toDto(PrevEmergencyCard entity);
}
