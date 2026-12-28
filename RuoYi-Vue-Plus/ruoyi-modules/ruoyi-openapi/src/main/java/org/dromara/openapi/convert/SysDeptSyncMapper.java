package org.dromara.openapi.convert;

import org.dromara.openapi.domain.dto.SysDeptSyncDto;
import org.dromara.system.domain.SysDept;
import io.github.linpeilie.Converter;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.MappingConstants;

/**
 * SysDeptSyncDto 转换器
 */
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SysDeptSyncMapper {

    /**
     * DTO 转 Entity
     */
    SysDept toEntity(SysDeptSyncDto dto);
}
