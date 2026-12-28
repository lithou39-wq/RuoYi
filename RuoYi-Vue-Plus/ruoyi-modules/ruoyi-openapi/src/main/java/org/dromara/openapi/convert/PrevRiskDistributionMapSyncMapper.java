package org.dromara.openapi.convert;

import org.dromara.domain.PrevRiskDistributionMap;
import org.dromara.openapi.domain.dto.PrevRiskDistributionMapSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 风险分布图 同步转换器
 */
@Mapper(componentModel = "spring")
public interface PrevRiskDistributionMapSyncMapper {

    PrevRiskDistributionMapSyncMapper INSTANCE = Mappers.getMapper(PrevRiskDistributionMapSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    PrevRiskDistributionMap toEntity(PrevRiskDistributionMapSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    PrevRiskDistributionMapSyncDto toDto(PrevRiskDistributionMap entity);
}
