package com.gmeyer.MyQuestionnaire.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionWithResponsesDTO {

    private QuestionDTO question;
    private List<ResponseDTO> responses;
}
