package org.dromara.openapi.convert;

import org.dromara.domain.PrevRiskObject;
import org.dromara.openapi.domain.dto.PrevRiskObjectSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 风险分析对象 同步转换器
 */
@Mapper(componentModel = "spring")
public interface PrevRiskObjectSyncMapper {

    PrevRiskObjectSyncMapper INSTANCE = Mappers.getMapper(PrevRiskObjectSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    PrevRiskObject toEntity(PrevRiskObjectSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    PrevRiskObjectSyncDto toDto(PrevRiskObject entity);
}
