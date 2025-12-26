package com.avtechky.banking.mapper;

import com.avtechky.banking.data.UserDto;
import com.avtechky.banking.entity.User;

public class UserMapper {

    public static UserDto entityToDto(User user) {
        return UserDto.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .imageUrl(user.getImageUrl())
                .phoneNumber(user.getPhoneNumber())
                .city(user.getCity())
                .state(user.getState())
                .build();
    }

}
