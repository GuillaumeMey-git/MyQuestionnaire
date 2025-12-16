package com.gmeyer.MyQuestionnaire.exception.handlers;

import com.gmeyer.MyQuestionnaire.exception.ErrorCodes;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ErrorDTO {

    private Integer httpCode;
    private ErrorCodes code;
    private String message;
    private List<String> Errors = new ArrayList<>();

}
