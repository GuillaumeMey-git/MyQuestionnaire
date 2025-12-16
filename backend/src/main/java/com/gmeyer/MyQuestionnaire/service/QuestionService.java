package com.gmeyer.MyQuestionnaire.service;

import com.gmeyer.MyQuestionnaire.DTO.QuestionDTO;
import com.gmeyer.MyQuestionnaire.exception.EntityNotFoundException;
import com.gmeyer.MyQuestionnaire.exception.ErrorCodes;
import com.gmeyer.MyQuestionnaire.exception.InvalidEntityException;
import com.gmeyer.MyQuestionnaire.model.Questionnaire;
import com.gmeyer.MyQuestionnaire.repository.QuestionRepository;
import com.gmeyer.MyQuestionnaire.repository.QuestionnaireRepository;
import com.gmeyer.MyQuestionnaire.validator.QuestionValidator;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class QuestionService {

    private final QuestionRepository questionRepository;
    private final QuestionnaireRepository questionnaireRepository;

    public QuestionService(QuestionRepository questionRepository,
                           QuestionnaireRepository questionnaireRepository) {
        this.questionRepository = questionRepository;
        this.questionnaireRepository = questionnaireRepository;
    }

    public QuestionDTO create(QuestionDTO questionDTO) {
        List<String> errors = QuestionValidator.validate(questionDTO);
        if (!errors.isEmpty()) {
            throw new InvalidEntityException(
                    "Question is not valid",
                    ErrorCodes.QUESTION_NOT_VALID,
                    errors
            );
        }

        // Récupérer le questionnaire
        Questionnaire questionnaire = questionnaireRepository.findById(questionDTO.getIdQuestionnaire())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Questionnaire non trouvé avec l'ID : " + questionDTO.getIdQuestionnaire(),
                        ErrorCodes.QUESTIONNAIRE_NOT_FOUND
                ));

        return QuestionDTO.fromEntity(
                questionRepository.save(QuestionDTO.toEntity(questionDTO, questionnaire))
        );
    }

    public QuestionDTO getById(Integer id) {
        if (id == null) {
            throw new InvalidEntityException(
                    "Question id manquant",
                    ErrorCodes.QUESTION_NOT_FOUND
            );
        }

        return questionRepository.findById(id)
                .map(QuestionDTO::fromEntity)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Aucune question avec l'ID = " + id,
                        ErrorCodes.QUESTION_NOT_FOUND
                ));
    }

    public List<QuestionDTO> findByQuestionnaire(Integer questionnaireId) {
        if (questionnaireId == null) {
            throw new InvalidEntityException(
                    "Questionnaire id manquant",
                    ErrorCodes.QUESTIONNAIRE_NOT_FOUND
            );
        }

        return questionRepository.findByQuestionnaireId(questionnaireId)
                .stream()
                .map(QuestionDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public QuestionDTO update(Integer id, QuestionDTO questionDTO) {
        if (id == null) {
            throw new InvalidEntityException(
                    "Question id manquant",
                    ErrorCodes.QUESTION_NOT_VALID
            );
        }

        // Vérifier que la question existe
        if (!questionRepository.existsById(id)) {
            throw new EntityNotFoundException(
                    "Aucune question avec l'ID = " + id,
                    ErrorCodes.QUESTION_NOT_FOUND
            );
        }

        List<String> errors = QuestionValidator.validate(questionDTO);
        if (!errors.isEmpty()) {
            throw new InvalidEntityException(
                    "Question is not valid",
                    ErrorCodes.QUESTION_NOT_VALID,
                    errors
            );
        }

        // Récupérer le questionnaire
        Questionnaire questionnaire = questionnaireRepository.findById(questionDTO.getIdQuestionnaire())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Questionnaire non trouvé avec l'ID : " + questionDTO.getIdQuestionnaire(),
                        ErrorCodes.QUESTIONNAIRE_NOT_FOUND
                ));

        questionDTO.setId(id);
        return QuestionDTO.fromEntity(
                questionRepository.save(QuestionDTO.toEntity(questionDTO, questionnaire))
        );
    }

    public void delete(Integer id) {
        if (id == null) {
            throw new InvalidEntityException(
                    "Question id manquant",
                    ErrorCodes.QUESTION_NOT_FOUND
            );
        }

        if (!questionRepository.existsById(id)) {
            throw new EntityNotFoundException(
                    "Aucune question avec l'ID = " + id,
                    ErrorCodes.QUESTION_NOT_FOUND
            );
        }

        questionRepository.deleteById(id);
    }
}