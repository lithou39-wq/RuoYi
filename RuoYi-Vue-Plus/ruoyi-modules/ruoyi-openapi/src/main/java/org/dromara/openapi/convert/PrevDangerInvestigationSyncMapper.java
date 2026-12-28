package org.dromara.openapi.convert;

import org.dromara.domain.PrevDangerInvestigation;
import org.dromara.openapi.domain.dto.PrevDangerInvestigationSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 隐患信息数据 同步转换器
 */
@Mapper(componentModel = "spring")
public interface PrevDangerInvestigationSyncMapper {

    PrevDangerInvestigationSyncMapper INSTANCE = Mappers.getMapper(PrevDangerInvestigationSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    PrevDangerInvestigation toEntity(PrevDangerInvestigationSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    PrevDangerInvestigationSyncDto toDto(PrevDangerInvestigation entity);
}
