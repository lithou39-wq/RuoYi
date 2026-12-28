package org.dromara.openapi.convert;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.dromara.openapi.domain.dto.BaseEquipmentRecordSyncDto;
import org.dromara.domain.BaseEquipmentRecord;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BaseEquipmentRecordSyncMapper {

    BaseEquipmentRecord toEntity(BaseEquipmentRecordSyncDto dto);

    BaseEquipmentRecordSyncDto toDto(BaseEquipmentRecord entity);
}
