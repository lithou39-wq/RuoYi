package org.dromara.openapi.convert;

import org.dromara.domain.PrevRiskUnit;
import org.dromara.openapi.domain.dto.PrevRiskUnitSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 风险分析单元 同步转换器
 */
@Mapper(componentModel = "spring")
public interface PrevRiskUnitSyncMapper {

    PrevRiskUnitSyncMapper INSTANCE = Mappers.getMapper(PrevRiskUnitSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    PrevRiskUnit toEntity(PrevRiskUnitSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    PrevRiskUnitSyncDto toDto(PrevRiskUnit entity);
}
