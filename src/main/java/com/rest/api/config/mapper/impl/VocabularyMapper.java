package com.rest.api.config.mapper.impl;

import com.rest.api.config.mapper.Mapper;
import com.rest.api.mvc.model.dto.common.DictionaryDto;
import com.rest.api.mvc.model.entity.unit.UnitCollectionEntity;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Mapper implementation for mapping between {@link UnitCollectionEntity} and {@link DictionaryDto}.
 */
@Component
public class VocabularyMapper implements Mapper<UnitCollectionEntity, DictionaryDto> {
    private final ModelMapper modelMapper;

    /**
     * Constructor to initialize VocabularyMapper with a ModelMapper instance.
     *
     * @param modelMapper The ModelMapper instance used for object mapping.
     */
    public VocabularyMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    /**
     * Maps a {@link UnitCollectionEntity} instance to a {@link DictionaryDto} instance.
     *
     * @param unitCollectionEntity The UnitCollectionEntity object to be mapped.
     * @return A DictionaryDto object after mapping.
     */
    @Override
    public DictionaryDto mapTo(UnitCollectionEntity unitCollectionEntity) {
        return modelMapper.map(unitCollectionEntity, DictionaryDto.class);
    }

    /**
     * Maps a {@link DictionaryDto} instance back to a {@link UnitCollectionEntity} instance.
     *
     * @param dictionaryDto The DictionaryDto object to be mapped.
     * @return A UnitCollectionEntity object after mapping.
     */
    @Override
    public UnitCollectionEntity mapFrom(DictionaryDto dictionaryDto) {
        return modelMapper.map(dictionaryDto, UnitCollectionEntity.class);
    }

    /**
     * Maps a list of {@link UnitCollectionEntity} instances to a list of {@link DictionaryDto} instances.
     *
     * @param sourceList The list of UnitCollectionEntity objects to be mapped.
     * @return A list of DictionaryDto objects after mapping.
     */
    @Override
    public List<DictionaryDto> mapListTo(List<UnitCollectionEntity> sourceList) {
        return sourceList
                .stream()
                .map(element -> modelMapper.map(element, DictionaryDto.class))
                .collect(Collectors.toList());
    }
}
