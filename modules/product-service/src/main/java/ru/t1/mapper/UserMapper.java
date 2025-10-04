package ru.t1.mapper;

import org.mapstruct.*;
import ru.t1.dto.UserDto;
import ru.t1.model.User;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE,
        componentModel = MappingConstants.ComponentModel.SPRING,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface UserMapper {

    User toEntity(UserDto userDto);

    void updateUserFromDto(UserDto dto, @MappingTarget User product);

    UserDto toUserDto(User user);
}
