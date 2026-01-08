package com.example.relations.user;

import com.example.relations.user.dto.UserRequestDto;
import com.example.relations.user.dto.UserResponseDto;
import com.example.relations.user.dto.UserUpdateDto;
import com.example.relations.user.entity.User;
import com.example.relations.user.mapper.UserMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserService(
            UserRepository userRepository,
            UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    User findById(Long id){
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found."));
    }

    public UserResponseDto createUser(UserRequestDto userRequestDto) {
        User user = userMapper.toEntity(userRequestDto);
        User savedUser = userRepository.save(user);
        return userMapper.toDto(savedUser);
    }

    public List<UserResponseDto> getUsers(){
        List<User> users = userRepository.findAll();
        return userMapper.toDtoList(users);
    }

    public UserResponseDto getUser(Long id){
        User user = findById(id);
        return userMapper.toDto(user);
    }

    public UserResponseDto replace(Long id, UserUpdateDto userUpdateDto){

        User user = findById(id);
        userMapper.updateEntityFromDto(userUpdateDto, user);

        User updatedUser = userRepository.save(user);
        return userMapper.toDto(updatedUser);
    }

    public UserResponseDto update(Long id, UserUpdateDto userUpdateDto){

        User user = findById(id);
        userMapper.partialUpdateEntityFromDto(userUpdateDto, user);
        User updatedUser = userRepository.save(user);
        return userMapper.toDto(updatedUser);
    }

}
