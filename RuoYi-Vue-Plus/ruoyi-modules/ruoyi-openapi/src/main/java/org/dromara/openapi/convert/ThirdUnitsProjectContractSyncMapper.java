package org.dromara.openapi.convert;

import org.dromara.domain.ThirdUnitsProjectContract;
import org.dromara.openapi.domain.dto.ThirdUnitsProjectContractSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 第三方单位项目合同 同步转换器
 */
@Mapper(componentModel = "spring")
public interface ThirdUnitsProjectContractSyncMapper {

    ThirdUnitsProjectContractSyncMapper INSTANCE = Mappers.getMapper(ThirdUnitsProjectContractSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    ThirdUnitsProjectContract toEntity(ThirdUnitsProjectContractSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    ThirdUnitsProjectContractSyncDto toDto(ThirdUnitsProjectContract entity);
}
