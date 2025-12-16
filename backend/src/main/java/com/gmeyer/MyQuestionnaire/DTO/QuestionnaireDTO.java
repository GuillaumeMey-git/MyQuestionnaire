package com.gmeyer.MyQuestionnaire.DTO;

import com.gmeyer.MyQuestionnaire.model.Category;
import com.gmeyer.MyQuestionnaire.model.Questionnaire;
import com.gmeyer.MyQuestionnaire.model.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionnaireDTO {

    private Integer id;
    private String title;
    private Integer like;
    private Integer iduser;
    private Integer idcategorie;
    private String username;      // Nouveau champ
    private String categoryName;  // Nouveau champ


    public static QuestionnaireDTO fromEntity(Questionnaire questionnaire) {
        if (questionnaire == null) {
            return null;
        }

        return QuestionnaireDTO.builder()
                .id(questionnaire.getId())
                .title(questionnaire.getTitle())
                .like(questionnaire.getNbLike())
                .iduser(questionnaire.getUser() != null ? questionnaire.getUser().getId() : null)
                .idcategorie(questionnaire.getCategory() != null ? questionnaire.getCategory().getId() : null)
                .username(questionnaire.getUser() != null ? questionnaire.getUser().getUsername() : null)
                .categoryName(questionnaire.getCategory() != null ? questionnaire.getCategory().getCategoryName() : null)
                .build();
    }


    public static Questionnaire toEntity(QuestionnaireDTO dto, User user, Category category) {
        if (dto == null) {
            return null;
        }

        Questionnaire questionnaire = new Questionnaire();
        questionnaire.setId(dto.getId());
        questionnaire.setTitle(dto.getTitle());
        questionnaire.setNbLike(dto.getLike());
        questionnaire.setUser(user);
        questionnaire.setCategory(category);
        return questionnaire;
    }
}