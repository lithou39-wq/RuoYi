package org.dromara.openapi.convert;

import org.dromara.domain.EmeEmeMedicalOrg;
import org.dromara.openapi.domain.dto.EmeEmeMedicalOrgSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 医疗机构资源 同步转换器
 */
@Mapper(componentModel = "spring")
public interface EmeEmeMedicalOrgSyncMapper {

    EmeEmeMedicalOrgSyncMapper INSTANCE = Mappers.getMapper(EmeEmeMedicalOrgSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    EmeEmeMedicalOrg toEntity(EmeEmeMedicalOrgSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    EmeEmeMedicalOrgSyncDto toDto(EmeEmeMedicalOrg entity);
}
