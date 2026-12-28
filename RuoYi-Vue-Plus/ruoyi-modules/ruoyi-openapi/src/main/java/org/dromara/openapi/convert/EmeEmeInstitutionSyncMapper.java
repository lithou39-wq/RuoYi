package org.dromara.openapi.convert;

import org.dromara.domain.EmeEmeInstitution;
import org.dromara.openapi.domain.dto.EmeEmeInstitutionSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 应急机构 同步转换器
 */
@Mapper(componentModel = "spring")
public interface EmeEmeInstitutionSyncMapper {

    EmeEmeInstitutionSyncMapper INSTANCE = Mappers.getMapper(EmeEmeInstitutionSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    EmeEmeInstitution toEntity(EmeEmeInstitutionSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    EmeEmeInstitutionSyncDto toDto(EmeEmeInstitution entity);
}
