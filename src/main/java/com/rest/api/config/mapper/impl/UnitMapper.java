package com.rest.api.config.mapper.impl;

import com.rest.api.config.mapper.Mapper;
import com.rest.api.mvc.model.dto.unit.UnitDto;
import com.rest.api.mvc.model.entity.unit.UnitEntity;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Mapper implementation for mapping between {@link UnitEntity} and {@link UnitDto}.
 */
@Component
public class UnitMapper implements Mapper<UnitEntity, UnitDto> {
    private final ModelMapper modelMapper;

    /**
     * Constructor to initialize UnitMapper with a ModelMapper instance.
     *
     * @param modelMapper The ModelMapper instance used for object mapping.
     */
    public UnitMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    /**
     * Maps a {@link UnitEntity} instance to a {@link UnitDto} instance.
     *
     * @param unitEntity The UnitEntity object to be mapped.
     * @return A UnitDto object after mapping.
     */
    @Override
    public UnitDto mapTo(UnitEntity unitEntity) {
        return modelMapper.map(unitEntity, UnitDto.class);
    }

    /**
     * Maps a {@link UnitDto} instance back to a {@link UnitEntity} instance.
     *
     * @param unitDto The UnitDto object to be mapped.
     * @return A UnitEntity object after mapping.
     */
    @Override
    public UnitEntity mapFrom(UnitDto unitDto) {
        return modelMapper.map(unitDto, UnitEntity.class);
    }

    /**
     * Maps a list of {@link UnitEntity} instances to a list of {@link UnitDto} instances.
     *
     * @param sourceList The list of UnitEntity objects to be mapped.
     * @return A list of UnitDto objects after mapping.
     */
    @Override
    public List<UnitDto> mapListTo(List<UnitEntity> sourceList) {
        return sourceList
                .stream()
                .map(element -> modelMapper.map(element, UnitDto.class))
                .collect(Collectors.toList());
    }
}