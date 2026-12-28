package org.dromara.openapi.convert;

import org.dromara.domain.ParkBan;
import org.dromara.openapi.domain.dto.ParkBanSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 禁限控目录 同步转换器
 */
@Mapper(componentModel = "spring")
public interface ParkBanSyncMapper {

    ParkBanSyncMapper INSTANCE = Mappers.getMapper(ParkBanSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    ParkBan toEntity(ParkBanSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    ParkBanSyncDto toDto(ParkBan entity);
}
