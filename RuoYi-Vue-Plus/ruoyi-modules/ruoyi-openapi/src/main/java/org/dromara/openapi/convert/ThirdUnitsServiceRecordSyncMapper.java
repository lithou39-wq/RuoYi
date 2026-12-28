package org.dromara.openapi.convert;

import org.dromara.domain.ThirdUnitsServiceRecord;
import org.dromara.openapi.domain.dto.ThirdUnitsServiceRecordSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 第三方单位服务记录登记 同步转换器
 */
@Mapper(componentModel = "spring")
public interface ThirdUnitsServiceRecordSyncMapper {

    ThirdUnitsServiceRecordSyncMapper INSTANCE = Mappers.getMapper(ThirdUnitsServiceRecordSyncMapper.class);

    @Mapping(target = "delFlag", expression = "java(Long.parseLong(dto.getDelFlag()))")
    ThirdUnitsServiceRecord toEntity(ThirdUnitsServiceRecordSyncDto dto);

    @Mapping(target = "delFlag", expression = "java(String.valueOf(entity.getDelFlag()))")
    ThirdUnitsServiceRecordSyncDto toDto(ThirdUnitsServiceRecord entity);
}
