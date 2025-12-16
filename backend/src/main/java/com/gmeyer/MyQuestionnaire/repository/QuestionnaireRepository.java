package com.gmeyer.MyQuestionnaire.repository;

import com.gmeyer.MyQuestionnaire.model.Questionnaire;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionnaireRepository extends JpaRepository<Questionnaire, Integer> {

    List<Questionnaire> findByUserId(Integer userId);

    List<Questionnaire> findByCategoryId(Integer categoryId);
}
