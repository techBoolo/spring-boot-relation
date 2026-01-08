package com.example.relations.user.mapper;

import com.example.relations.user.dto.UserRequestDto;
import com.example.relations.user.dto.UserResponseDto;
import com.example.relations.user.dto.UserUpdateDto;
import com.example.relations.user.entity.User;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "id", ignore = true)
    User toEntity(UserRequestDto userRequestDto);

    UserResponseDto toDto(User user);

    List<UserResponseDto> toDtoList(List<User> users);

    @Mapping(target = "id", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDto(UserUpdateDto userUpdateDto, @MappingTarget User user);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "emails", ignore = true)
    @BeanMapping(
            nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
    qualifiedByName = "mergeEmails")
    void partialUpdateEntityFromDto(UserUpdateDto userUpdateDto, @MappingTarget User user);

    @Named("mergeEmails")
    @AfterMapping
    default void mergeEmails(UserUpdateDto userUpdateDto, @MappingTarget User user){

        if (userUpdateDto.emails() != null) {
//            // we have to check with null other wise will get error nullpointer
            user.getEmails().addAll(userUpdateDto.emails());
        }
    }
}
