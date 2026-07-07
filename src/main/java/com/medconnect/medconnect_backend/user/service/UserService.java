package com.medconnect.medconnect_backend.user.service;

import com.medconnect.medconnect_backend.cloudinary.CloudinaryService;
import com.medconnect.medconnect_backend.user.dto.CreateUserDTO;
import com.medconnect.medconnect_backend.user.dto.LoginResponseDTO;
import com.medconnect.medconnect_backend.user.entity.User;
import com.medconnect.medconnect_backend.user.enums.Provider;
import com.medconnect.medconnect_backend.user.enums.Role;
import com.medconnect.medconnect_backend.user.security.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.medconnect.medconnect_backend.user.repository.UserRepository;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final CloudinaryService cloudinaryService;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService, CloudinaryService cloudinaryService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.cloudinaryService = cloudinaryService;
    }

    public User createUser(CreateUserDTO request, MultipartFile profilePicture) {
        Optional<User> userExist = userRepository.findByEmail(request.getEmail());

        if (userExist.isPresent()) {
            throw new RuntimeException("This user exist!");
        }

        User user = new User();
        String imageUrl = cloudinaryService.uploadImage(profilePicture);

        user.setRole(request.getRole());
        user.setNameLastname(request.getNameLastname());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setTelephone(request.getTelephone());
        user.setProfilePicture(imageUrl);
        user.setGender(request.getGender());
        user.setDateBirth(request.getDateBirth());
        user.setBloodType(request.getBloodType());

        return userRepository.save(user);
    }

    public List<User> users() {
        return userRepository.findAll();
    }

    public LoginResponseDTO login(String email, String password, Role role) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid Email"));

        boolean passwordMatch = passwordEncoder.matches(password, user.getPassword());

        if (!passwordMatch) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid Password");
        }

        if (role != user.getRole()) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid Role");
        }

        String token = jwtService.generatedToken(user);

        return new LoginResponseDTO(token, user.getRole(), "Login successful");
    }

    /*public LoginResponseDTO googleLogin(String fullName, String email, Role role) {
        Optional<User> existingUser = userRepository.findByEmail(email);

        User user;

        if (existingUser.isPresent()) {
            user = existingUser.get();
        } else {
            user = new User();

            user.setFullName(fullName);
            user.setEmail(email);
            user.setRole(role);
            user.setProvider(Provider.GOOGLE);
            user.setActive(true);
            user = userRepository.save(user);
        }

        String token = jwtService.generatedToken(user);

        return new LoginResponseDTO(token, user.getRole(), "Google login successful!");
    } */
}