package org.dromara.openapi.convert;

import org.dromara.domain.ThirdUnitsViolationRecords;
import org.dromara.openapi.domain.dto.ThirdUnitsViolationRecordsSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 第三方违规记录登记 同步转换器
 */
@Mapper(componentModel = "spring")
public interface ThirdUnitsViolationRecordsSyncMapper {

    ThirdUnitsViolationRecordsSyncMapper INSTANCE = Mappers.getMapper(ThirdUnitsViolationRecordsSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    ThirdUnitsViolationRecords toEntity(ThirdUnitsViolationRecordsSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    ThirdUnitsViolationRecordsSyncDto toDto(ThirdUnitsViolationRecords entity);
}
