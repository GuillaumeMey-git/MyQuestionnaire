package com.gmeyer.MyQuestionnaire.service;

import com.gmeyer.MyQuestionnaire.DTO.ResponseDTO;
import com.gmeyer.MyQuestionnaire.exception.EntityNotFoundException;
import com.gmeyer.MyQuestionnaire.exception.ErrorCodes;
import com.gmeyer.MyQuestionnaire.exception.InvalidEntityException;
import com.gmeyer.MyQuestionnaire.model.Question;
import com.gmeyer.MyQuestionnaire.repository.QuestionRepository;
import com.gmeyer.MyQuestionnaire.repository.ResponseRepository;
import com.gmeyer.MyQuestionnaire.validator.ResponseValidator;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ResponseService {

    private final ResponseRepository responseRepository;
    private final QuestionRepository questionRepository;

    public ResponseService(ResponseRepository responseRepository,
                           QuestionRepository questionRepository) {
        this.responseRepository = responseRepository;
        this.questionRepository = questionRepository;
    }

    public ResponseDTO create(ResponseDTO responseDTO) {
        List<String> errors = ResponseValidator.validate(responseDTO);
        if (!errors.isEmpty()) {
            throw new InvalidEntityException(
                    "Response is not valid",
                    ErrorCodes.RESPONSE_NOT_VALID,
                    errors
            );
        }

        // Récupérer la question
        Question question = questionRepository.findById(responseDTO.getIdQuestion())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Question non trouvée avec l'ID : " + responseDTO.getIdQuestion(),
                        ErrorCodes.QUESTION_NOT_FOUND
                ));

        return ResponseDTO.fromEntity(
                responseRepository.save(ResponseDTO.toEntity(responseDTO, question))
        );
    }

    public ResponseDTO getById(Integer id) {
        if (id == null) {
            throw new InvalidEntityException(
                    "Response id manquant",
                    ErrorCodes.RESPONSE_NOT_FOUND
            );
        }

        return responseRepository.findById(id)
                .map(ResponseDTO::fromEntity)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Aucune réponse avec l'ID = " + id,
                        ErrorCodes.RESPONSE_NOT_FOUND
                ));
    }

    public List<ResponseDTO> findByQuestion(Integer questionId) {
        if (questionId == null) {
            throw new InvalidEntityException(
                    "Question id manquant",
                    ErrorCodes.QUESTION_NOT_FOUND
            );
        }

        return responseRepository.findByQuestionId(questionId)
                .stream()
                .map(ResponseDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public ResponseDTO update(Integer id, ResponseDTO responseDTO) {
        if (id == null) {
            throw new InvalidEntityException(
                    "Response id manquant",
                    ErrorCodes.RESPONSE_NOT_VALID
            );
        }

        // Vérifier que la réponse existe
        if (!responseRepository.existsById(id)) {
            throw new EntityNotFoundException(
                    "Aucune réponse avec l'ID = " + id,
                    ErrorCodes.RESPONSE_NOT_FOUND
            );
        }

        List<String> errors = ResponseValidator.validate(responseDTO);
        if (!errors.isEmpty()) {
            throw new InvalidEntityException(
                    "Response is not valid",
                    ErrorCodes.RESPONSE_NOT_VALID,
                    errors
            );
        }

        // Récupérer la question
        Question question = questionRepository.findById(responseDTO.getIdQuestion())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Question non trouvée avec l'ID : " + responseDTO.getIdQuestion(),
                        ErrorCodes.QUESTION_NOT_FOUND
                ));

        responseDTO.setId(id);
        return ResponseDTO.fromEntity(
                responseRepository.save(ResponseDTO.toEntity(responseDTO, question))
        );
    }

    public void delete(Integer id) {
        if (id == null) {
            throw new InvalidEntityException(
                    "Response id manquant",
                    ErrorCodes.RESPONSE_NOT_FOUND
            );
        }

        if (!responseRepository.existsById(id)) {
            throw new EntityNotFoundException(
                    "Aucune réponse avec l'ID = " + id,
                    ErrorCodes.RESPONSE_NOT_FOUND
            );
        }

        responseRepository.deleteById(id);
    }
}