package org.dromara.openapi.convert;

import org.dromara.domain.PrevGovCheckRecord;
import org.dromara.openapi.domain.dto.PrevGovCheckRecordSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 专项检查记录 同步转换器
 */
@Mapper(componentModel = "spring")
public interface PrevGovCheckRecordSyncMapper {

    PrevGovCheckRecordSyncMapper INSTANCE = Mappers.getMapper(PrevGovCheckRecordSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    PrevGovCheckRecord toEntity(PrevGovCheckRecordSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    PrevGovCheckRecordSyncDto toDto(PrevGovCheckRecord entity);
}
