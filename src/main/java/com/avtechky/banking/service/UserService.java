package com.avtechky.banking.service;

import com.avtechky.banking.data.UserDto;
import com.avtechky.banking.entity.User;
import com.avtechky.banking.mapper.UserMapper;
import com.avtechky.banking.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public UserDto currentUser() {
        final User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return UserMapper.entityToDto(user);
    }

    public List<UserDto> users() {
        final List<User> users = userRepository.findAllByOrderByUsernameAsc();
        List<UserDto> userDtos = new ArrayList<>();
        users.forEach(user -> userDtos.add(UserMapper.entityToDto(user)));
        return userDtos;
    }


    public UserDto updateUser(Long id, UserDto userDto) {
        final User user = userRepository.findById(id).orElseThrow(()-> new RuntimeException("User not found with id: " + id));
        user.setFirstName(userDto.getFirstName());
        user.setLastName(userDto.getLastName());
        user.setEmail(userDto.getEmail());
        user.setPhoneNumber(userDto.getPhoneNumber());
        user.setImageUrl(userDto.getImageUrl());
        user.setCity(userDto.getCity());
        user.setState(userDto.getState());
        User savedUser = userRepository.save(user);
        return UserMapper.entityToDto(savedUser);
    }
}
