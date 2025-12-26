package com.avtechky.banking.controller;

import com.avtechky.banking.data.*;
import com.avtechky.banking.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto loginRequestDto) {
        return ResponseEntity.ok(authService.login(loginRequestDto));
    }
//    private String userName;
//    private String password;
//    private String firstName;
//    private String lastName;
//    private String email;
//    private String phoneNumber;
//    private String address;
//    private String city;
//    private String state;

    @PostMapping(path = "/signup", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<SignupResponseDto> signup(@RequestParam("userName") String userName,
                                                    @RequestParam("password") String password,
                                                    @RequestParam("firstName") String firstName,
                                                    @RequestParam("lastName") String lastName,
                                                    @RequestParam("email") String email,
                                                    @RequestParam("phoneNumber") String phoneNumber,
                                                    @RequestParam("address") String address,
                                                    @RequestParam("city") String city,
                                                    @RequestParam("state") String state,
                                                    @RequestParam("image") MultipartFile image
                                                    ) {
        SignupRequestDto signupRequestDto = new SignupRequestDto(userName, password, firstName, lastName, email, phoneNumber, address, city, state);
        return ResponseEntity.ok(authService.signup(signupRequestDto, image));
    }

    @PostMapping("/refreshToken")
    public ResponseEntity<LoginResponseDto> refreshToken(@RequestBody RefreshTokenRequestDto refreshTokenRequestDto) {
        return ResponseEntity.ok(authService.refreshToken(refreshTokenRequestDto));
    }
}
