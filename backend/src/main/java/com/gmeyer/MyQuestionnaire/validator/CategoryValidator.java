package com.gmeyer.MyQuestionnaire.validator;

import com.gmeyer.MyQuestionnaire.DTO.CategoryDTO;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

public class CategoryValidator {

    public static List<String> validate(CategoryDTO categoryDTO) {
        List<String> errors = new ArrayList<>();

        if(categoryDTO==null || !StringUtils.hasLength(categoryDTO.getCategoryName())) {
            errors.add("Veuillez remplir le nom de la categorie");
        }

        return errors;
    }

}
