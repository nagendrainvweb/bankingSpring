package com.avtechky.banking.data;

import lombok.Data;

@Data
public class LoginRequestDto {
    private String username;
    private String password;
}
