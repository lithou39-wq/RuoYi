package org.dromara.openapi.convert;

import org.dromara.domain.ThirdUnitsBlacklistPerson;
import org.dromara.openapi.domain.dto.ThirdUnitsBlacklistPersonSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 黑名单管理-人员 同步转换器
 */
@Mapper(componentModel = "spring")
public interface ThirdUnitsBlacklistPersonSyncMapper {

    ThirdUnitsBlacklistPersonSyncMapper INSTANCE = Mappers.getMapper(ThirdUnitsBlacklistPersonSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    ThirdUnitsBlacklistPerson toEntity(ThirdUnitsBlacklistPersonSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    ThirdUnitsBlacklistPersonSyncDto toDto(ThirdUnitsBlacklistPerson entity);
}
