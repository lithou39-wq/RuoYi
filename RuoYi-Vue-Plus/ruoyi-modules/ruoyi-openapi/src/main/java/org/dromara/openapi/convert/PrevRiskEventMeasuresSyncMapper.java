package org.dromara.openapi.convert;

import org.dromara.domain.PrevRiskEventMeasures;
import org.dromara.openapi.domain.dto.PrevRiskEventMeasuresSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 风险管控措施数据 同步转换器
 */
@Mapper(componentModel = "spring")
public interface PrevRiskEventMeasuresSyncMapper {

    PrevRiskEventMeasuresSyncMapper INSTANCE = Mappers.getMapper(PrevRiskEventMeasuresSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    PrevRiskEventMeasures toEntity(PrevRiskEventMeasuresSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    PrevRiskEventMeasuresSyncDto toDto(PrevRiskEventMeasures entity);
}
