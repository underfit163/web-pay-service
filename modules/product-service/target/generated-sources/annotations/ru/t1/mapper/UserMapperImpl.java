package ru.t1.mapper;

import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import ru.t1.dto.UserDto;
import ru.t1.model.User;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-04T16:04:41+0400",
    comments = "version: 1.6.0, compiler: javac, environment: Java 22.0.2 (Eclipse Adoptium)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public User toEntity(UserDto userDto) {
        if ( userDto == null ) {
            return null;
        }

        User user = new User();

        user.setId( userDto.getId() );
        user.setUsername( userDto.getUsername() );

        return user;
    }

    @Override
    public void updateUserFromDto(UserDto dto, User product) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            product.setId( dto.getId() );
        }
        if ( dto.getUsername() != null ) {
            product.setUsername( dto.getUsername() );
        }
    }

    @Override
    public UserDto toUserDto(User user) {
        if ( user == null ) {
            return null;
        }

        UserDto userDto = new UserDto();

        userDto.setId( user.getId() );
        userDto.setUsername( user.getUsername() );

        return userDto;
    }
}
