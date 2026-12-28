package org.dromara.openapi.convert;

import org.dromara.domain.EmeEmeWarehouse;
import org.dromara.openapi.domain.dto.EmeEmeWarehouseSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 应急物资仓库 同步转换器
 */
@Mapper(componentModel = "spring")
public interface EmeEmeWarehouseSyncMapper {

    EmeEmeWarehouseSyncMapper INSTANCE = Mappers.getMapper(EmeEmeWarehouseSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    EmeEmeWarehouse toEntity(EmeEmeWarehouseSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    EmeEmeWarehouseSyncDto toDto(EmeEmeWarehouse entity);
}
