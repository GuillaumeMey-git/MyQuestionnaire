package com.gmeyer.MyQuestionnaire.DTO;

import com.gmeyer.MyQuestionnaire.model.Category;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CategoryDTO {

    private Integer id;
    private String categoryName;


    public static CategoryDTO fromEntity(Category category) {
        if (category == null) {
            return null; // TODO: throw exception
        }

        return CategoryDTO.builder()
                .id(category.getId())
                .categoryName(category.getCategoryName())
                .build();
    }

    public static Category toEntity(CategoryDTO dto) {
        if (dto == null) {
            return null; // TODO: throw exception
        }

        Category category = new Category();
        category.setId(dto.getId());
        category.setCategoryName(dto.getCategoryName());
        return category;
    }
}
