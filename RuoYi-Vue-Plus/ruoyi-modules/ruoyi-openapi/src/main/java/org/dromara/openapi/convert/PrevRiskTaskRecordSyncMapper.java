package org.dromara.openapi.convert;

import org.dromara.domain.PrevRiskTaskRecord;
import org.dromara.openapi.domain.dto.PrevRiskTaskRecordSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 隐患排查记录 同步转换器
 */
@Mapper(componentModel = "spring")
public interface PrevRiskTaskRecordSyncMapper {

    PrevRiskTaskRecordSyncMapper INSTANCE = Mappers.getMapper(PrevRiskTaskRecordSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    PrevRiskTaskRecord toEntity(PrevRiskTaskRecordSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    PrevRiskTaskRecordSyncDto toDto(PrevRiskTaskRecord entity);
}
