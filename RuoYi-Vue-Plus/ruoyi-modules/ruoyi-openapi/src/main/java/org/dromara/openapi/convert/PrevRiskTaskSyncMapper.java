package org.dromara.openapi.convert;

import org.dromara.domain.PrevRiskTask;
import org.dromara.openapi.domain.dto.PrevRiskTaskSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 隐患排查任务数据 同步转换器
 */
@Mapper(componentModel = "spring")
public interface PrevRiskTaskSyncMapper {

    PrevRiskTaskSyncMapper INSTANCE = Mappers.getMapper(PrevRiskTaskSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    PrevRiskTask toEntity(PrevRiskTaskSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    PrevRiskTaskSyncDto toDto(PrevRiskTask entity);
}
