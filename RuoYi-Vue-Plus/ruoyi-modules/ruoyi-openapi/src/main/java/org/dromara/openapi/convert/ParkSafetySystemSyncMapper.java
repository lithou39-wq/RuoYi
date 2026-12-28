package org.dromara.openapi.convert;

import org.dromara.domain.ParkSafetySystem;
import org.dromara.openapi.domain.dto.ParkSafetySystemSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 园区安全管理体系 同步转换器
 */
@Mapper(componentModel = "spring")
public interface ParkSafetySystemSyncMapper {

    ParkSafetySystemSyncMapper INSTANCE = Mappers.getMapper(ParkSafetySystemSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    ParkSafetySystem toEntity(ParkSafetySystemSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    ParkSafetySystemSyncDto toDto(ParkSafetySystem entity);
}
