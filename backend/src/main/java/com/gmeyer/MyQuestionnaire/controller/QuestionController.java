package com.gmeyer.MyQuestionnaire.controller;

import com.gmeyer.MyQuestionnaire.DTO.QuestionDTO;
import com.gmeyer.MyQuestionnaire.service.QuestionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/questions")
public class QuestionController {

    private final QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @PostMapping
    public ResponseEntity<QuestionDTO> create(@RequestBody QuestionDTO questionDTO) {
        return ResponseEntity.ok(questionService.create(questionDTO));
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuestionDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(questionService.getById(id));
    }

    @GetMapping("/questionnaire/{questionnaireId}")
    public ResponseEntity<List<QuestionDTO>> findByQuestionnaire(@PathVariable Integer questionnaireId) {
        return ResponseEntity.ok(questionService.findByQuestionnaire(questionnaireId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<QuestionDTO> update(@PathVariable Integer id, @RequestBody QuestionDTO questionDTO) {
        return ResponseEntity.ok(questionService.update(id, questionDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        questionService.delete(id);
        return ResponseEntity.noContent().build();
    }
}