package com.algorceries.api.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.algorceries.api.dto.HouseholdCreateDto;
import com.algorceries.api.dto.HouseholdViewDto;
import com.algorceries.api.entity.Household;

@Mapper(componentModel = "spring")
public interface HouseholdMapper {

    HouseholdViewDto entityToViewDto(Household household);

    @Mapping(
        target = "users",
        ignore = true
    )
    @Mapping(
        target = "recipes",
        ignore = true
    )
    Household createDtoToEntity(HouseholdCreateDto householdCreateDto);
}
