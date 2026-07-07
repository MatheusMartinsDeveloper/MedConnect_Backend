package com.medconnect.medconnect_backend.user.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;
import com.medconnect.medconnect_backend.user.enums.Role;

@Getter
@Setter
@AllArgsConstructor
public class LoginResponseDTO {
    private String token;
    private Role role;
    private String message;
}