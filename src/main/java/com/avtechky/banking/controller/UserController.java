package com.avtechky.banking.controller;

import com.avtechky.banking.data.UserDto;
import com.avtechky.banking.entity.User;
import com.avtechky.banking.mapper.UserMapper;
import com.avtechky.banking.service.AuthService;
import com.avtechky.banking.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {

    private final AuthService authService;
    private final UserService userService;

    @GetMapping("/profile")
    public ResponseEntity<UserDto> currentUser() {
    return ResponseEntity.ok(userService.currentUser());
    }

    @GetMapping()
    public ResponseEntity<List<UserDto>> users() {
        return ResponseEntity.ok(userService.users());
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserDto> updateUser(@PathVariable Long id, @RequestBody UserDto userDto) {
        return ResponseEntity.ok(userService.updateUser(id, userDto));
    }
}
