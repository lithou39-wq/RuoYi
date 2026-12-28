package org.dromara.openapi.convert;

import org.dromara.domain.ParkBasicInfo;
import org.dromara.openapi.domain.dto.ParkBasicInfoSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 园区基础信息 同步转换器
 */
@Mapper(componentModel = "spring")
public interface ParkBasicInfoSyncMapper {

    ParkBasicInfoSyncMapper INSTANCE = Mappers.getMapper(ParkBasicInfoSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    ParkBasicInfo toEntity(ParkBasicInfoSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    ParkBasicInfoSyncDto toDto(ParkBasicInfo entity);
}
