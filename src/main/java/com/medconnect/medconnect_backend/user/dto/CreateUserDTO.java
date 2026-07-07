package com.medconnect.medconnect_backend.user.dto;

import lombok.Getter;
import lombok.Setter;
import com.medconnect.medconnect_backend.user.enums.Role;
import com.medconnect.medconnect_backend.user.enums.Provider;

@Getter
@Setter
public class CreateUserDTO {
    private Role role;
    private String nameLastname;
    private String email;
    private String password;
    private String telephone;
    private String gender;
    private String dateBirth;
    private String bloodType;
    private Provider provider;
}