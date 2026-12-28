package org.dromara.openapi.convert;

import org.dromara.domain.EnforcementRecord;
import org.dromara.openapi.domain.dto.EnforcementRecordSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 执法检查记录内容 同步转换器
 */
@Mapper(componentModel = "spring")
public interface EnforcementRecordSyncMapper {

    EnforcementRecordSyncMapper INSTANCE = Mappers.getMapper(EnforcementRecordSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    EnforcementRecord toEntity(EnforcementRecordSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    EnforcementRecordSyncDto toDto(EnforcementRecord entity);
}
