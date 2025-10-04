package ru.t1.service;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.validation.annotation.Validated;
import ru.t1.dto.UserDto;

import java.util.List;

@Validated
public interface UserService {

    UserDto createUser(@NotBlank String username);

    UserDto getUserById(@NotNull Long id);

    List<UserDto> getAllUsers();

    boolean deleteUser(@NotNull Long id);

    UserDto updateUser(@NotNull UserDto userDto);

    List<UserDto> searchUsers(@NotBlank String pattern);

}
