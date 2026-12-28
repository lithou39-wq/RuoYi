package org.dromara.openapi.convert;

import org.dromara.domain.ThirdUnitsProjectInfo;
import org.dromara.openapi.domain.dto.ThirdUnitsProjectInfoSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 第三方单位项目基本信息 同步转换器
 */
@Mapper(componentModel = "spring")
public interface ThirdUnitsProjectInfoSyncMapper {

    ThirdUnitsProjectInfoSyncMapper INSTANCE = Mappers.getMapper(ThirdUnitsProjectInfoSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    ThirdUnitsProjectInfo toEntity(ThirdUnitsProjectInfoSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    ThirdUnitsProjectInfoSyncDto toDto(ThirdUnitsProjectInfo entity);
}
