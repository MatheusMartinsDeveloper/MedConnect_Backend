package com.medconnect.medconnect_backend.user.dto;

import com.medconnect.medconnect_backend.user.enums.Role;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginRequestDTO {
    private String email;
    private String password;
    private Role role;
}