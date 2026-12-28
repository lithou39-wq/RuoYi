package org.dromara.openapi.convert;

import org.dromara.domain.PrevRiskUnitStop;
import org.dromara.openapi.domain.dto.PrevRiskUnitStopSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 停用/检修记录 同步转换器
 */
@Mapper(componentModel = "spring")
public interface PrevRiskUnitStopSyncMapper {

    PrevRiskUnitStopSyncMapper INSTANCE = Mappers.getMapper(PrevRiskUnitStopSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    PrevRiskUnitStop toEntity(PrevRiskUnitStopSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    PrevRiskUnitStopSyncDto toDto(PrevRiskUnitStop entity);
}
