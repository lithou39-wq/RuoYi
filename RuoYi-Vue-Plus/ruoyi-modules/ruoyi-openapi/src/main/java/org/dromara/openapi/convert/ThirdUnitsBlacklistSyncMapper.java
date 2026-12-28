package org.dromara.openapi.convert;

import org.dromara.domain.ThirdUnitsBlacklist;
import org.dromara.openapi.domain.dto.ThirdUnitsBlacklistSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 黑名单管理 同步转换器
 */
@Mapper(componentModel = "spring")
public interface ThirdUnitsBlacklistSyncMapper {

    ThirdUnitsBlacklistSyncMapper INSTANCE = Mappers.getMapper(ThirdUnitsBlacklistSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    ThirdUnitsBlacklist toEntity(ThirdUnitsBlacklistSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    ThirdUnitsBlacklistSyncDto toDto(ThirdUnitsBlacklist entity);
}
