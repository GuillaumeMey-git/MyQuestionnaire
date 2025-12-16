package com.gmeyer.MyQuestionnaire.validator;

import com.gmeyer.MyQuestionnaire.DTO.QuestionnaireDTO;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

public class QuestionnaireValidator {

    public static List<String> validate(QuestionnaireDTO questionnaireDTO) {
        List<String> errors = new ArrayList<>();

        if (questionnaireDTO == null) {
            errors.add("Le questionnaire ne peut pas être null");
            return errors;
        }

        if (!StringUtils.hasLength(questionnaireDTO.getTitle())) {
            errors.add("Veuillez remplir le titre du questionnaire");
        }

        if (questionnaireDTO.getIduser() == null) {
            errors.add("Veuillez associer un utilisateur au questionnaire");
        }

        if (questionnaireDTO.getIdcategorie() == null) {
            errors.add("Veuillez associer une catégorie au questionnaire");
        }

        return errors;
    }
}