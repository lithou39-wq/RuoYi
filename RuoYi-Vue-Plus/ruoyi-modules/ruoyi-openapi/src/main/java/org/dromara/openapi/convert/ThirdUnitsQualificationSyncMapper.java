package org.dromara.openapi.convert;

import org.dromara.domain.ThirdUnitsQualification;
import org.dromara.openapi.domain.dto.ThirdUnitsQualificationSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 第三方单位资质 同步转换器
 */
@Mapper(componentModel = "spring")
public interface ThirdUnitsQualificationSyncMapper {

    ThirdUnitsQualificationSyncMapper INSTANCE = Mappers.getMapper(ThirdUnitsQualificationSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    ThirdUnitsQualification toEntity(ThirdUnitsQualificationSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    ThirdUnitsQualificationSyncDto toDto(ThirdUnitsQualification entity);
}
