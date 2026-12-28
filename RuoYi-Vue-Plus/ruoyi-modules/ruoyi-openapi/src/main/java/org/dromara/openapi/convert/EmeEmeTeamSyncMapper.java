package org.dromara.openapi.convert;

import org.dromara.domain.EmeEmeTeam;
import org.dromara.openapi.domain.dto.EmeEmeTeamSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 应急救援队伍 同步转换器
 */
@Mapper(componentModel = "spring")
public interface EmeEmeTeamSyncMapper {

    EmeEmeTeamSyncMapper INSTANCE = Mappers.getMapper(EmeEmeTeamSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    EmeEmeTeam toEntity(EmeEmeTeamSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    EmeEmeTeamSyncDto toDto(EmeEmeTeam entity);
}
