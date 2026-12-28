package org.dromara.openapi.convert;

import org.dromara.domain.ThirdUnitsSafetyTraining;
import org.dromara.openapi.domain.dto.ThirdUnitsSafetyTrainingSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 第三方单位安全教育培训记录 同步转换器
 */
@Mapper(componentModel = "spring")
public interface ThirdUnitsSafetyTrainingSyncMapper {

    ThirdUnitsSafetyTrainingSyncMapper INSTANCE = Mappers.getMapper(ThirdUnitsSafetyTrainingSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    ThirdUnitsSafetyTraining toEntity(ThirdUnitsSafetyTrainingSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    ThirdUnitsSafetyTrainingSyncDto toDto(ThirdUnitsSafetyTraining entity);
}
