package com.gmeyer.MyQuestionnaire.validator;

import com.gmeyer.MyQuestionnaire.DTO.UserDTO;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class UserValidator {

    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
    );

    public static List<String> validate(UserDTO userDTO) {
        List<String> errors = new ArrayList<>();

        if (userDTO == null) {
            errors.add("L'utilisateur ne peut pas être null");
            return errors;
        }

        if (!StringUtils.hasLength(userDTO.getUsername())) {
            errors.add("Veuillez remplir le nom d'utilisateur");
        }

        if (!StringUtils.hasLength(userDTO.getEmail())) {
            errors.add("Veuillez remplir l'email");
        } else if (!EMAIL_PATTERN.matcher(userDTO.getEmail()).matches()) {
            errors.add("L'email n'est pas valide");
        }

        if (!StringUtils.hasLength(userDTO.getPassword())) {
            errors.add("Veuillez remplir le mot de passe");
        } else if (userDTO.getPassword().length() < 6) {
            errors.add("Le mot de passe doit contenir au moins 6 caractères");
        }

        return errors;
    }
}