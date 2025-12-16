package com.gmeyer.MyQuestionnaire.exception;

public enum ErrorCodes {

    USER_NOT_FOUND(1000),
    USER_NOT_VALID(1001),
    USER_ALREADY_EXIST(1002),

    CATEGORY_NOT_FOUND(2000),
    CATEGORY_NOT_VALID(2001),
    CATEGORY_ALREADY_EXIST(2002),

    QUESTION_NOT_FOUND(3000),
    QUESTION_NOT_VALID(3001),
    QUESTION_ALREADY_EXIST(3002),

    QUESTIONNAIRE_NOT_FOUND(4000),
    QUESTIONNAIRE_NOT_VALID(4001),
    QUESTIONNAIRE_ALREADY_EXIST(4002),

    RESPONSE_NOT_FOUND(5000),
    RESPONSE_NOT_VALID(5001),
    RESPONSE_ALREADY_EXIST(5002);


    private int code;

    ErrorCodes(int code) {
        this.code = code;
    }
    public int getCode() {
        return code;
    }
}
