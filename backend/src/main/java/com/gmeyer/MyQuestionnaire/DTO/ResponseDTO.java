package com.gmeyer.MyQuestionnaire.DTO;

import com.gmeyer.MyQuestionnaire.model.Question;
import com.gmeyer.MyQuestionnaire.model.Response;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ResponseDTO {

    private Integer id;
    private String text;
    private Boolean isRight;
    private Integer idQuestion;


    public static ResponseDTO fromEntity(Response response) {
        if (response == null) {
            return null; // TODO: throw exception
        }

        return ResponseDTO.builder()
                .id(response.getId())
                .text(response.getText())
                .isRight(response.getIsRight())
                .idQuestion(response.getQuestion() != null ? response.getQuestion().getId() : null)
                .build();
    }


    public static Response toEntity(ResponseDTO dto, Question question) {
        if (dto == null) {
            return null; // TODO: throw exception
        }

        Response response = new Response();
        response.setId(dto.getId());
        response.setText(dto.getText());
        response.setIsRight(dto.getIsRight());
        response.setQuestion(question);
        return response;
    }
}
