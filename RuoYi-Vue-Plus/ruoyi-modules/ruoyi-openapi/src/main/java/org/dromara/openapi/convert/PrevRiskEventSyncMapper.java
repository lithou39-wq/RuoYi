package org.dromara.openapi.convert;

import org.dromara.domain.PrevRiskEvent;
import org.dromara.openapi.domain.dto.PrevRiskEventSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 风险事件信息 同步转换器
 */
@Mapper(componentModel = "spring")
public interface PrevRiskEventSyncMapper {

    PrevRiskEventSyncMapper INSTANCE = Mappers.getMapper(PrevRiskEventSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    PrevRiskEvent toEntity(PrevRiskEventSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    PrevRiskEventSyncDto toDto(PrevRiskEvent entity);
}
