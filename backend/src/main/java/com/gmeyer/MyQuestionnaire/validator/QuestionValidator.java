package com.gmeyer.MyQuestionnaire.validator;

import com.gmeyer.MyQuestionnaire.DTO.QuestionDTO;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

public class QuestionValidator {

    public static List<String> validate(QuestionDTO questionDTO) {
        List<String> errors = new ArrayList<>();

        if (questionDTO == null) {
            errors.add("La question ne peut pas être null");
            return errors;
        }

        if (!StringUtils.hasLength(questionDTO.getText())) {
            errors.add("Veuillez remplir le texte de la question");
        }

        if (questionDTO.getIdQuestionnaire() == null) {
            errors.add("Veuillez associer un questionnaire à la question");
        }

        return errors;
    }
}