package com.example.relations.user;

import com.example.relations.user.dto.UserRequestDto;
import com.example.relations.user.dto.UserResponseDto;
import com.example.relations.user.dto.UserUpdateDto;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    public final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public UserResponseDto create(
            @Valid @RequestBody UserRequestDto userRequestDto){
       return userService.createUser(userRequestDto);
    }

    @GetMapping
    public List<UserResponseDto> getUsers(){
        return userService.getUsers();
    }

    @GetMapping("/{id}")
    public UserResponseDto getUser(@PathVariable Long id){
        return userService.getUser(id);
    }

    @PutMapping("/{id}")
    public UserResponseDto replace(
            @PathVariable Long id,
            @Valid @RequestBody UserUpdateDto userUpdateDto){
        return userService.replace(id, userUpdateDto);
    }

    @PatchMapping("/{id}")
    public UserResponseDto update(
            @PathVariable Long id,
            @Valid @RequestBody UserUpdateDto userUpdateDto
    ){
        return userService.update(id, userUpdateDto);
    }
}
