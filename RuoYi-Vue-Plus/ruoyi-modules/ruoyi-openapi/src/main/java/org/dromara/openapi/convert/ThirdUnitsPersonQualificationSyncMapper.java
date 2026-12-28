package org.dromara.openapi.convert;

import org.dromara.domain.ThirdUnitsPersonQualification;
import org.dromara.openapi.domain.dto.ThirdUnitsPersonQualificationSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 第三方人员资质 同步转换器
 */
@Mapper(componentModel = "spring")
public interface ThirdUnitsPersonQualificationSyncMapper {

    ThirdUnitsPersonQualificationSyncMapper INSTANCE = Mappers.getMapper(ThirdUnitsPersonQualificationSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    ThirdUnitsPersonQualification toEntity(ThirdUnitsPersonQualificationSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    ThirdUnitsPersonQualificationSyncDto toDto(ThirdUnitsPersonQualification entity);
}
