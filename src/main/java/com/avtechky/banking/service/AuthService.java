package com.avtechky.banking.service;

import com.avtechky.banking.data.*;
import com.avtechky.banking.entity.LoginLogEntity;
import com.avtechky.banking.entity.User;
import com.avtechky.banking.error.UserAlreadyExistsException;
import com.avtechky.banking.repository.LoginLogRepository;
import com.avtechky.banking.repository.UserRepository;
import com.avtechky.banking.security.AuthUtils;
import com.avtechky.banking.utils.FileUploadHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final AuthenticationManager authenticationManager;
    private final AuthUtils authUtils;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final LoginLogRepository loginLogRepository;

    public LoginResponseDto login(LoginRequestDto loginRequestDto) {
        User userCheck = userRepository.findByUsername(loginRequestDto.getUsername()).orElseThrow(()-> new UsernameNotFoundException("Invalid username"));
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(), loginRequestDto.getPassword())
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);
        User user = (User) authentication.getPrincipal();
        return getLoginResponseDto(user);
    }

    private LoginResponseDto getLoginResponseDto(User user) {
        String token = authUtils.generateAccessToken(user);
        String refreshToken = authUtils.generateRefreshToken(user);
        LoginLogEntity loginLogEntity = new LoginLogEntity();
        loginLogEntity.setUser(user);
        loginLogEntity.setAccessToken(token);
        loginLogEntity.setRefreshToken(refreshToken);
        loginLogEntity.setUsername(user.getUsername());
        loginLogRepository.save(loginLogEntity);
        return new LoginResponseDto(token,refreshToken, user.getId());
    }

    public SignupResponseDto signup(SignupRequestDto signupRequestDto, MultipartFile image) {
        try {
            User user = userRepository.findByUsername(signupRequestDto.getUserName()).orElse(null);
            if (user != null) throw new UserAlreadyExistsException("User already exists");
            String fileName = "";
                if(!image.isEmpty()){
                    File uploadDir = FileUploadHelper.getUploadFileDir();
                    fileName = System.currentTimeMillis() + "_" + image.getOriginalFilename();
                    File uploadFile =  new File(FileUploadHelper.getUploadDirPath() + File.separator+ fileName);
                    image.transferTo(uploadFile);
                }
                User userEntity =                     User.builder().
                        username(signupRequestDto.getUserName())
                        .password(passwordEncoder.encode(signupRequestDto.getPassword()))
                        .firstName(signupRequestDto.getFirstName())
                        .lastName(signupRequestDto.getLastName())
                        .email(signupRequestDto.getEmail())
                        .phoneNumber(signupRequestDto.getPhoneNumber())
                        .address(signupRequestDto.getAddress())
                        .city(signupRequestDto.getCity())
                        .state(signupRequestDto.getState())
                        .build();
                if(!fileName.isEmpty()){
                    userEntity.setImageUrl("/"+ FileUploadHelper.ROOT_UPLOAD_PATH+"/"+ fileName);
                }
            user = userRepository.save(
                userEntity
            );
            return new SignupResponseDto(user.getId(), user.getUsername());
        }catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    public LoginResponseDto refreshToken(RefreshTokenRequestDto refreshTokenRequestDto) {
        String refreshToken = refreshTokenRequestDto.getRefreshToken();
        String username = authUtils.getUsernameFromRefreshToken(refreshToken);
        User user = userRepository.findByUsername(username).orElseThrow(()-> new UsernameNotFoundException("User not found"));

        return getLoginResponseDto(user);
    }
}
