package com.gmeyer.MyQuestionnaire.service;

import com.gmeyer.MyQuestionnaire.DTO.CategoryDTO;
import com.gmeyer.MyQuestionnaire.exception.EntityNotFoundException;
import com.gmeyer.MyQuestionnaire.exception.ErrorCodes;
import com.gmeyer.MyQuestionnaire.exception.InvalidEntityException;
import com.gmeyer.MyQuestionnaire.repository.CategoryRepository;
import com.gmeyer.MyQuestionnaire.validator.CategoryValidator;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public CategoryDTO create(CategoryDTO categoryDTO) {
        List<String> errors = CategoryValidator.validate(categoryDTO);
        if (!errors.isEmpty()) {
            throw new InvalidEntityException(
                    "Category is not valid",
                    ErrorCodes.CATEGORY_NOT_VALID,
                    errors
            );
        }

        return CategoryDTO.fromEntity(
                categoryRepository.save(CategoryDTO.toEntity(categoryDTO))
        );
    }

    public CategoryDTO getById(Integer id) {
        if (id == null) {
            throw new InvalidEntityException(
                    "Category id manquant",
                    ErrorCodes.CATEGORY_NOT_FOUND
            );
        }

        return categoryRepository.findById(id)
                .map(CategoryDTO::fromEntity)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Aucune catégorie avec l'ID = " + id,
                        ErrorCodes.CATEGORY_NOT_FOUND
                ));
    }

    public List<CategoryDTO> findAll() {
        return categoryRepository.findAll()
                .stream()
                .map(CategoryDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public void delete(Integer id) {
        if (id == null) {
            throw new InvalidEntityException(
                    "Category id manquant",
                    ErrorCodes.CATEGORY_NOT_FOUND
            );
        }
        if (!categoryRepository.existsById(id)) {
            throw new EntityNotFoundException(
                    "Aucune catégorie avec l'ID = " + id,
                    ErrorCodes.CATEGORY_NOT_FOUND
            );
        }
        categoryRepository.deleteById(id);
    }
}
