package org.dromara.openapi.convert;

import org.dromara.domain.EmeEmeExpert;
import org.dromara.openapi.domain.dto.EmeEmeExpertSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 应急专家 同步转换器
 */
@Mapper(componentModel = "spring")
public interface EmeEmeExpertSyncMapper {

    EmeEmeExpertSyncMapper INSTANCE = Mappers.getMapper(EmeEmeExpertSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    EmeEmeExpert toEntity(EmeEmeExpertSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    EmeEmeExpertSyncDto toDto(EmeEmeExpert entity);
}
