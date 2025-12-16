package com.gmeyer.MyQuestionnaire.repository;

import com.gmeyer.MyQuestionnaire.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Integer> {

    List<Question> findByQuestionnaireId(Integer questionnaireId);
}