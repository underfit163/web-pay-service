package ru.t1.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.t1.dto.UserDto;
import ru.t1.mapper.UserMapper;
import ru.t1.model.User;
import ru.t1.repository.UserRepository;

import java.util.List;

@Transactional(readOnly = true)
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;
    private final UserRepository userRepository;

    @Transactional
    @Override
    public UserDto createUser(String username) {
        if (userRepository.existsByUsername(username)) {
            throw new IllegalArgumentException("User with entered username already exists. Name: %s"
                    .formatted(username));
        }
        User user = new User();
        user.setUsername(username);
        return userMapper.toUserDto(userRepository.save(user));
    }

    @Override
    public UserDto getUserById(Long id) {
        return userRepository.findById(id).map(userMapper::toUserDto)
                .orElseThrow(() -> new EntityNotFoundException("User with entered id not found. Id: %d"
                        .formatted(id)));
    }

    @Override
    public List<UserDto> getAllUsers() {
        return userRepository.findAll().stream()
                .map(userMapper::toUserDto).toList();
    }

    @Transactional
    @Override
    public boolean deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            return false;
        }
        userRepository.deleteById(id);
        return true;
    }

    @Transactional
    @Override
    public UserDto updateUser(UserDto userDto) {
        if (!userRepository.existsById(userDto.getId())) {
            throw new IllegalArgumentException("User with entered id not found. Id: %d".formatted(userDto.getId()));
        }
        User user = new User();
        userMapper.updateUserFromDto(userDto, user);
        return userMapper.toUserDto(userRepository.save(user));
    }

    @Override
    public List<UserDto> searchUsers(String pattern) {
        return userRepository.searchByUsername(pattern).stream()
                .map(userMapper::toUserDto).toList();
    }
}