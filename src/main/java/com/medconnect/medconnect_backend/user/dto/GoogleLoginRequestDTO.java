package com.medconnect.medconnect_backend.user.dto;

import com.medconnect.medconnect_backend.user.enums.Role;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GoogleLoginRequestDTO {
    private String fullName;
    private String email;
    private Role role;
}