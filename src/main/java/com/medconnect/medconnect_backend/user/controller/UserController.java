package com.medconnect.medconnect_backend.user.controller;

import com.medconnect.medconnect_backend.user.dto.CreateUserDTO;
import com.medconnect.medconnect_backend.user.dto.GoogleLoginRequestDTO;
import com.medconnect.medconnect_backend.user.dto.LoginRequestDTO;
import com.medconnect.medconnect_backend.user.dto.LoginResponseDTO;
import com.medconnect.medconnect_backend.user.entity.User;
import com.medconnect.medconnect_backend.user.enums.Provider;
import com.medconnect.medconnect_backend.user.enums.Role;
import com.medconnect.medconnect_backend.user.service.UserService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

   @PostMapping(value = "/register", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public User newUser(@ModelAttribute CreateUserDTO request, @RequestPart("profilePicture") MultipartFile profilePicture) {
        System.out.println("Entrou!");
        System.out.println(request);
        System.out.println(profilePicture.getOriginalFilename());

        return userService.createUser(request, profilePicture);
    }

    @GetMapping()
    public List<User> allUsers() {
        return this.userService.users();
    }

    @PostMapping("/login")
    public LoginResponseDTO login(@RequestBody LoginRequestDTO request) {
        return userService.login(request.getEmail(), request.getPassword(), request.getRole());
    }

    /*@PostMapping("/login/google")
    public LoginResponseDTO loginGoogle(@RequestBody GoogleLoginRequestDTO request) {
        return userService.googleLogin(request.getFullName(), request.getEmail(), request.getRole());
    }*/
}