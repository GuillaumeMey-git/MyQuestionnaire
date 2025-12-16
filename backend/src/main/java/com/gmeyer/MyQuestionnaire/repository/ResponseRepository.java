package com.gmeyer.MyQuestionnaire.repository;

import com.gmeyer.MyQuestionnaire.model.Response;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResponseRepository extends JpaRepository<Response, Integer> {

    List<Response> findByQuestionId(Integer questionId);
}
