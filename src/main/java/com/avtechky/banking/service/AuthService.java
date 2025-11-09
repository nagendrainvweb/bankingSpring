package com.avtechky.banking.service;

import com.avtechky.banking.data.LoginRequestDto;
import com.avtechky.banking.data.LoginResponseDto;
import com.avtechky.banking.data.SignupRequestDto;
import com.avtechky.banking.data.SignupResponseDto;
import com.avtechky.banking.entity.User;
import com.avtechky.banking.error.UserAlreadyExistsException;
import com.avtechky.banking.repository.UserRepository;
import com.avtechky.banking.security.AuthUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final AuthenticationManager authenticationManager;
    private final AuthUtils authUtils;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public LoginResponseDto login(LoginRequestDto loginRequestDto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(), loginRequestDto.getPassword())
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);
        User user = (User) authentication.getPrincipal();
        String token = authUtils.generateAccessToken(user);
        return new LoginResponseDto(token,user.getId());
    }

    public SignupResponseDto signup(SignupRequestDto signupRequestDto) {
        User user = userRepository.findByUsername(signupRequestDto.getUserName()).orElse(null);
        if(user != null) throw new UserAlreadyExistsException("User already exists");
         user = userRepository.save(
                User.builder().
                        username(signupRequestDto.getUserName())
                        .password(passwordEncoder.encode(signupRequestDto.getPassword()))
                        .firstName(signupRequestDto.getFirstName())
                        .lastName(signupRequestDto.getLastName())
                        .email(signupRequestDto.getEmail())
                        .phoneNumber(signupRequestDto.getPhoneNumber())
                        .address(signupRequestDto.getAddress())
                        .city(signupRequestDto.getCity())
                        .state(signupRequestDto.getState())
                        .build()
        );
         return new SignupResponseDto(user.getId(),user.getUsername());
    }


}
