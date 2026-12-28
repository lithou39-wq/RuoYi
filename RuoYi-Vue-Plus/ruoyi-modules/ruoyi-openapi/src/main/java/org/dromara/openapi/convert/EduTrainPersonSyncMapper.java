package org.dromara.openapi.convert;

import org.dromara.domain.EduTrainPerson;
import org.dromara.openapi.domain.dto.EduTrainPersonSyncDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * EduTrainPerson 同步转换器
 */
@Mapper(componentModel = "spring")
public interface EduTrainPersonSyncMapper {

    EduTrainPersonSyncMapper INSTANCE = Mappers.getMapper(EduTrainPersonSyncMapper.class);

    EduTrainPerson toEntity(EduTrainPersonSyncDto dto);

    EduTrainPersonSyncDto toDto(EduTrainPerson entity);
}
