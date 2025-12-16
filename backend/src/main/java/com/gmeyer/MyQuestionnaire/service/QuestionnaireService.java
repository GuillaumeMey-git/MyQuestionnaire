package com.gmeyer.MyQuestionnaire.service;

import com.gmeyer.MyQuestionnaire.DTO.*;
import com.gmeyer.MyQuestionnaire.exception.EntityNotFoundException;
import com.gmeyer.MyQuestionnaire.exception.ErrorCodes;
import com.gmeyer.MyQuestionnaire.exception.InvalidEntityException;
import com.gmeyer.MyQuestionnaire.model.*;
import com.gmeyer.MyQuestionnaire.repository.*;
import com.gmeyer.MyQuestionnaire.validator.QuestionnaireValidator;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class QuestionnaireService {

    private final QuestionnaireRepository questionnaireRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final QuestionRepository questionRepository;
    private final ResponseRepository responseRepository;

    public QuestionnaireService(QuestionnaireRepository questionnaireRepository,
                                UserRepository userRepository,
                                CategoryRepository categoryRepository,
                                QuestionRepository questionRepository,
                                ResponseRepository responseRepository) {
        this.questionnaireRepository = questionnaireRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
        this.questionRepository = questionRepository;
        this.responseRepository = responseRepository;
    }

    public QuestionnaireDTO create(QuestionnaireDTO questionnaireDTO) {
        List<String> errors = QuestionnaireValidator.validate(questionnaireDTO);
        if (!errors.isEmpty()) {
            throw new InvalidEntityException(
                    "Questionnaire is not valid",
                    ErrorCodes.QUESTIONNAIRE_NOT_VALID,
                    errors
            );
        }

        // Récupérer l'utilisateur
        User user = userRepository.findById(questionnaireDTO.getIduser())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Utilisateur non trouvé avec l'ID : " + questionnaireDTO.getIduser(),
                        ErrorCodes.USER_NOT_FOUND
                ));

        // Récupérer la catégorie
        Category category = categoryRepository.findById(questionnaireDTO.getIdcategorie())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Catégorie non trouvée avec l'ID : " + questionnaireDTO.getIdcategorie(),
                        ErrorCodes.CATEGORY_NOT_FOUND
                ));

        // Initialiser nbLike à 0 si non défini
        if (questionnaireDTO.getLike() == null) {
            questionnaireDTO.setLike(0);
        }

        return QuestionnaireDTO.fromEntity(
                questionnaireRepository.save(QuestionnaireDTO.toEntity(questionnaireDTO, user, category))
        );
    }

    public QuestionnaireDTO getById(Integer id) {
        if (id == null) {
            throw new InvalidEntityException(
                    "Questionnaire id manquant",
                    ErrorCodes.QUESTIONNAIRE_NOT_FOUND
            );
        }

        return questionnaireRepository.findById(id)
                .map(QuestionnaireDTO::fromEntity)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Aucun questionnaire avec l'ID = " + id,
                        ErrorCodes.QUESTIONNAIRE_NOT_FOUND
                ));
    }

    public List<QuestionnaireDTO> findAll() {
        return questionnaireRepository.findAll()
                .stream()
                .map(QuestionnaireDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<QuestionnaireDTO> findByUser(Integer userId) {
        if (userId == null) {
            throw new InvalidEntityException(
                    "User id manquant",
                    ErrorCodes.USER_NOT_FOUND
            );
        }

        return questionnaireRepository.findByUserId(userId)
                .stream()
                .map(QuestionnaireDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<QuestionnaireDTO> findByCategory(Integer categoryId) {
        if (categoryId == null) {
            throw new InvalidEntityException(
                    "Category id manquant",
                    ErrorCodes.CATEGORY_NOT_FOUND
            );
        }

        return questionnaireRepository.findByCategoryId(categoryId)
                .stream()
                .map(QuestionnaireDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public QuestionnaireDTO update(Integer id, QuestionnaireDTO questionnaireDTO) {
        if (id == null) {
            throw new InvalidEntityException(
                    "Questionnaire id manquant",
                    ErrorCodes.QUESTIONNAIRE_NOT_VALID
            );
        }

        if (!questionnaireRepository.existsById(id)) {
            throw new EntityNotFoundException(
                    "Aucun questionnaire avec l'ID = " + id,
                    ErrorCodes.QUESTIONNAIRE_NOT_FOUND
            );
        }

        List<String> errors = QuestionnaireValidator.validate(questionnaireDTO);
        if (!errors.isEmpty()) {
            throw new InvalidEntityException(
                    "Questionnaire is not valid",
                    ErrorCodes.QUESTIONNAIRE_NOT_VALID,
                    errors
            );
        }

        User user = userRepository.findById(questionnaireDTO.getIduser())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Utilisateur non trouvé avec l'ID : " + questionnaireDTO.getIduser(),
                        ErrorCodes.USER_NOT_FOUND
                ));

        Category category = categoryRepository.findById(questionnaireDTO.getIdcategorie())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Catégorie non trouvée avec l'ID : " + questionnaireDTO.getIdcategorie(),
                        ErrorCodes.CATEGORY_NOT_FOUND
                ));

        questionnaireDTO.setId(id);
        return QuestionnaireDTO.fromEntity(
                questionnaireRepository.save(QuestionnaireDTO.toEntity(questionnaireDTO, user, category))
        );
    }


    public void delete(Integer id) {
        if (id == null) {
            throw new InvalidEntityException(
                    "Questionnaire id manquant",
                    ErrorCodes.QUESTIONNAIRE_NOT_FOUND
            );
        }

        if (!questionnaireRepository.existsById(id)) {
            throw new EntityNotFoundException(
                    "Aucun questionnaire avec l'ID = " + id,
                    ErrorCodes.QUESTIONNAIRE_NOT_FOUND
            );
        }
        questionnaireRepository.deleteById(id);
    }







    public QuestionnaireCompletDTO createComplete(QuestionnaireCompletDTO questionnaireCompletDTO) {
        // Validation du questionnaire
        List<String> errors = new ArrayList<>();

        if (questionnaireCompletDTO == null) {
            throw new InvalidEntityException(
                    "Le questionnaire complet ne peut pas être null",
                    ErrorCodes.QUESTIONNAIRE_NOT_VALID
            );
        }

        // Valider le questionnaire principal
        List<String> questionnaireErrors = QuestionnaireValidator.validate(questionnaireCompletDTO.getQuestionnaire());
        errors.addAll(questionnaireErrors);

        // Valider qu'il y a au moins 5 questions
        if (questionnaireCompletDTO.getQuestions() == null || questionnaireCompletDTO.getQuestions().size() < 5) {
            errors.add("Le questionnaire doit contenir au minimum 5 questions");
        }

        // Valider chaque question et ses réponses
        if (questionnaireCompletDTO.getQuestions() != null) {
            for (int i = 0; i < questionnaireCompletDTO.getQuestions().size(); i++) {
                QuestionWithResponsesDTO questionDTO = questionnaireCompletDTO.getQuestions().get(i);

                // Valider le texte de la question
                if (!StringUtils.hasLength(questionDTO.getQuestion().getText())) {
                    errors.add("La question n°" + (i + 1) + " doit avoir un texte");
                }

                // Valider qu'il y a entre 2 et 4 réponses
                if (questionDTO.getResponses() == null || questionDTO.getResponses().size() < 2) {
                    errors.add("La question n°" + (i + 1) + " doit avoir au minimum 2 réponses");
                } else if (questionDTO.getResponses().size() > 4) {
                    errors.add("La question n°" + (i + 1) + " doit avoir au maximum 4 réponses");
                }

                // Valider chaque réponse
                if (questionDTO.getResponses() != null) {
                    boolean hasCorrectAnswer = false;
                    for (int j = 0; j < questionDTO.getResponses().size(); j++) {
                        ResponseDTO responseDTO = questionDTO.getResponses().get(j);

                        if (!StringUtils.hasLength(responseDTO.getText())) {
                            errors.add("La réponse n°" + (j + 1) + " de la question n°" + (i + 1) + " doit avoir un texte");
                        }

                        if (responseDTO.getIsRight() == null) {
                            errors.add("La réponse n°" + (j + 1) + " de la question n°" + (i + 1) + " doit indiquer si elle est correcte");
                        } else if (responseDTO.getIsRight()) {
                            hasCorrectAnswer = true;
                        }
                    }

                    if (!hasCorrectAnswer) {
                        errors.add("La question n°" + (i + 1) + " doit avoir au moins une réponse correcte");
                    }
                }
            }
        }

        if (!errors.isEmpty()) {
            throw new InvalidEntityException(
                    "Le questionnaire complet n'est pas valide",
                    ErrorCodes.QUESTIONNAIRE_NOT_VALID,
                    errors
            );
        }

        // Créer le questionnaire
        QuestionnaireDTO questionnaireDTO = create(questionnaireCompletDTO.getQuestionnaire());

        // Créer les questions avec leurs réponses
        List<QuestionWithResponsesDTO> createdQuestions = new ArrayList<>();

        for (QuestionWithResponsesDTO questionWithResponses : questionnaireCompletDTO.getQuestions()) {
            // Créer la question
            QuestionDTO questionDTO = questionWithResponses.getQuestion();
            questionDTO.setIdQuestionnaire(questionnaireDTO.getId());

            Questionnaire questionnaire = questionnaireRepository.findById(questionDTO.getIdQuestionnaire())
                    .orElseThrow(() -> new EntityNotFoundException(
                            "Questionnaire non trouvé",
                            ErrorCodes.QUESTIONNAIRE_NOT_FOUND
                    ));

            Question savedQuestion = questionRepository.save(QuestionDTO.toEntity(questionDTO, questionnaire));
            QuestionDTO createdQuestion = QuestionDTO.fromEntity(savedQuestion);

            // Créer les réponses
            List<ResponseDTO> createdResponses = new ArrayList<>();
            for (ResponseDTO responseDTO : questionWithResponses.getResponses()) {
                responseDTO.setIdQuestion(createdQuestion.getId());

                Question questionEntity = questionRepository.findById(responseDTO.getIdQuestion())
                        .orElseThrow(() -> new EntityNotFoundException(
                                "Question non trouvée",
                                ErrorCodes.QUESTION_NOT_FOUND
                        ));

                Response savedResponse = responseRepository.save(ResponseDTO.toEntity(responseDTO, questionEntity));
                createdResponses.add(ResponseDTO.fromEntity(savedResponse));
            }

            QuestionWithResponsesDTO createdQuestionWithResponses = new QuestionWithResponsesDTO();
            createdQuestionWithResponses.setQuestion(createdQuestion);
            createdQuestionWithResponses.setResponses(createdResponses);
            createdQuestions.add(createdQuestionWithResponses);
        }

        QuestionnaireCompletDTO result = new QuestionnaireCompletDTO();
        result.setQuestionnaire(questionnaireDTO);
        result.setQuestions(createdQuestions);

        return result;
    }



    public QuestionnaireCompletDTO getCompleteById(Integer id) {
        if (id == null) {
            throw new InvalidEntityException(
                    "Questionnaire id manquant",
                    ErrorCodes.QUESTIONNAIRE_NOT_FOUND
            );
        }

        // Récupérer le questionnaire
        Questionnaire questionnaire = questionnaireRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Aucun questionnaire avec l'ID = " + id,
                        ErrorCodes.QUESTIONNAIRE_NOT_FOUND
                ));

        QuestionnaireDTO questionnaireDTO = QuestionnaireDTO.fromEntity(questionnaire);

        // Ajouter le username et categoryName
        if (questionnaire.getUser() != null) {
            questionnaireDTO.setUsername(questionnaire.getUser().getUsername());
        }
        if (questionnaire.getCategory() != null) {
            questionnaireDTO.setCategoryName(questionnaire.getCategory().getCategoryName());
        }

        // Récupérer toutes les questions du questionnaire
        List<Question> questions = questionRepository.findByQuestionnaireId(id);
        List<QuestionWithResponsesDTO> questionsWithResponses = new ArrayList<>();

        for (Question question : questions) {
            QuestionDTO questionDTO = QuestionDTO.fromEntity(question);

            // Récupérer toutes les réponses de la question
            List<Response> responses = responseRepository.findByQuestionId(question.getId());
            List<ResponseDTO> responseDTOs = responses.stream()
                    .map(ResponseDTO::fromEntity)
                    .collect(Collectors.toList());

            QuestionWithResponsesDTO questionWithResponses = new QuestionWithResponsesDTO();
            questionWithResponses.setQuestion(questionDTO);
            questionWithResponses.setResponses(responseDTOs);
            questionsWithResponses.add(questionWithResponses);
        }

        QuestionnaireCompletDTO result = new QuestionnaireCompletDTO();
        result.setQuestionnaire(questionnaireDTO);
        result.setQuestions(questionsWithResponses);

        return result;
    }

}