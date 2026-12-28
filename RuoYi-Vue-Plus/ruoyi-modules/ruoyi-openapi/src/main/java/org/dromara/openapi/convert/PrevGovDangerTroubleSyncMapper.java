package org.dromara.openapi.convert;

import org.dromara.domain.PrevGovDangerTrouble;
import org.dromara.openapi.domain.dto.PrevGovDangerTroubleSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 专项检查隐患信息 同步转换器
 */
@Mapper(componentModel = "spring")
public interface PrevGovDangerTroubleSyncMapper {

    PrevGovDangerTroubleSyncMapper INSTANCE = Mappers.getMapper(PrevGovDangerTroubleSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    PrevGovDangerTrouble toEntity(PrevGovDangerTroubleSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    PrevGovDangerTroubleSyncDto toDto(PrevGovDangerTrouble entity);
}
