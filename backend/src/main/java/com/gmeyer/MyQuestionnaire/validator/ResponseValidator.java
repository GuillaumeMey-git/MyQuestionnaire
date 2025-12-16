package com.gmeyer.MyQuestionnaire.validator;

import com.gmeyer.MyQuestionnaire.DTO.ResponseDTO;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

public class ResponseValidator {

    public static List<String> validate(ResponseDTO responseDTO) {
        List<String> errors = new ArrayList<>();

        if (responseDTO == null) {
            errors.add("La réponse ne peut pas être null");
            return errors;
        }

        if (!StringUtils.hasLength(responseDTO.getText())) {
            errors.add("Veuillez remplir le texte de la réponse");
        }

        if (responseDTO.getIsRight() == null) {
            errors.add("Veuillez indiquer si la réponse est correcte ou non");
        }

        if (responseDTO.getIdQuestion() == null) {
            errors.add("Veuillez associer une question à la réponse");
        }

        return errors;
    }
}