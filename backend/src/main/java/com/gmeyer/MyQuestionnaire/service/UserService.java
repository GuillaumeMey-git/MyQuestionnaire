package com.gmeyer.MyQuestionnaire.service;

import com.gmeyer.MyQuestionnaire.DTO.AuthResponseDTO;
import com.gmeyer.MyQuestionnaire.DTO.UserDTO;
import com.gmeyer.MyQuestionnaire.model.User;
import com.gmeyer.MyQuestionnaire.repository.UserRepository;
import com.gmeyer.MyQuestionnaire.validator.UserValidator;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.gmeyer.MyQuestionnaire.exception.EntityNotFoundException;
import com.gmeyer.MyQuestionnaire.exception.ErrorCodes;
import com.gmeyer.MyQuestionnaire.exception.InvalidEntityException;


import java.util.List;


@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }



    public AuthResponseDTO create(UserDTO userDTO) {

        List<String> errors = UserValidator.validate(userDTO);
        if (!errors.isEmpty()) {
            throw new InvalidEntityException(
                    "User is not valid",
                    ErrorCodes.USER_NOT_VALID,
                    errors
            );
        }
        if (userRepository.existsByEmail(userDTO.getEmail())) {
            throw new InvalidEntityException(
                    "Un utilisateur avec cet email existe déjà",
                    ErrorCodes.USER_ALREADY_EXIST
            );
        }
        userDTO.setPassword(
                passwordEncoder.encode(userDTO.getPassword())
        );
        User savedUser = userRepository.save(
                UserDTO.toEntity(userDTO)
        );
        String token = jwtService.generateToken(savedUser);
        return AuthResponseDTO.builder()
                .id(savedUser.getId())
                .username(savedUser.getUsername())
                .email(savedUser.getEmail())
                .token(token)
                .build();
    }


    public AuthResponseDTO login(UserDTO userDTO) {
        User user = userRepository.findByEmail(userDTO.getEmail())
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
        if (!passwordEncoder.matches(userDTO.getPassword(), user.getPassword())) {
            throw new RuntimeException("Mot de passe incorrect");
        }
        String token = jwtService.generateToken(user);
        return AuthResponseDTO.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .token(token)
                .build();
    }


    public UserDTO getById(Integer id) {
        if (id == null) {
            throw new InvalidEntityException(
                    "User id manquant",
                    ErrorCodes.USER_NOT_FOUND
            );
        }

        return userRepository.findById(id)
                .map(UserDTO::fromEntity)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Aucun utilisateur avec l'ID = " + id,
                        ErrorCodes.USER_NOT_FOUND
                ));
    }

    public UserDTO getByEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new InvalidEntityException(
                    "Email manquant",
                    ErrorCodes.USER_NOT_FOUND
            );
        }

        return userRepository.findByEmail(email)
                .map(UserDTO::fromEntity)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Aucun utilisateur avec l'email = " + email,
                        ErrorCodes.USER_NOT_FOUND
                ));
    }

    public void delete(Integer id) {
        if (id == null) {
            throw new InvalidEntityException(
                    "User id manquant",
                    ErrorCodes.USER_NOT_FOUND
            );
        }

        if (!userRepository.existsById(id)) {
            throw new EntityNotFoundException(
                    "Aucun utilisateur avec l'ID = " + id,
                    ErrorCodes.USER_NOT_FOUND
            );
        }

        userRepository.deleteById(id);
    }
}
