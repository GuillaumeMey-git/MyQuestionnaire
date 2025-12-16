package com.gmeyer.MyQuestionnaire.DTO;

import com.gmeyer.MyQuestionnaire.model.Question;
import com.gmeyer.MyQuestionnaire.model.Questionnaire;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionDTO {

    private Integer id;
    private String text;
    private Integer idQuestionnaire;

    public static QuestionDTO fromEntity(Question question) {
        if (question == null) {
            return null; // TODO: throw exception
        }

        return QuestionDTO.builder()
                .id(question.getId())
                .text(question.getText())
                .idQuestionnaire(
                        question.getQuestionnaire() != null
                                ? question.getQuestionnaire().getId()
                                : null
                )
                .build();
    }

    public static Question toEntity(QuestionDTO dto, Questionnaire questionnaire) {
        if (dto == null) {
            return null; // TODO: throw exception
        }

        Question question = new Question();
        question.setId(dto.getId());
        question.setText(dto.getText());
        question.setQuestionnaire(questionnaire);

        return question;
    }
}
