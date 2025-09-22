package com.rest.api.config.mapper.impl;

import com.rest.api.config.mapper.Mapper;
import com.rest.api.mvc.model.dto.user.UserDto;
import com.rest.api.mvc.model.entity.user.UserEntity;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Mapper implementation for mapping between {@link UserEntity} and {@link UserDto}.
 */
@Component
public class UserMapper implements Mapper<UserEntity, UserDto> {
    private final ModelMapper modelMapper;

    /**
     * Constructor to initialize UserMapper with a ModelMapper instance.
     *
     * @param modelMapper The ModelMapper instance used for object mapping.
     */
    public UserMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    /**
     * Maps a {@link UserEntity} instance to a {@link UserDto} instance.
     *
     * @param userEntity The UserEntity object to be mapped.
     * @return A UserDto object after mapping.
     */
    @Override
    public UserDto mapTo(UserEntity userEntity) {
        return modelMapper.map(userEntity, UserDto.class);
    }

    /**
     * Maps a {@link UserDto} instance back to a {@link UserEntity} instance.
     *
     * @param userDto The UserDto object to be mapped.
     * @return A UserEntity object after mapping.
     */
    @Override
    public UserEntity mapFrom(UserDto userDto) {
        return modelMapper.map(userDto, UserEntity.class);
    }

    /**
     * Maps a list of {@link UserEntity} instances to a list of {@link UserDto} instances.
     *
     * @param sourceList The list of UserEntity objects to be mapped.
     * @return A list of UserDto objects after mapping.
     */
    @Override
    public List<UserDto> mapListTo(List<UserEntity> sourceList) {
        return sourceList
                .stream()
                .map(element -> modelMapper.map(element, UserDto.class))
                .collect(Collectors.toList());
    }
}
