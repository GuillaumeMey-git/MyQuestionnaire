package com.gmeyer.MyQuestionnaire.controller;

import com.gmeyer.MyQuestionnaire.DTO.QuestionnaireCompletDTO;
import com.gmeyer.MyQuestionnaire.DTO.QuestionnaireDTO;
import com.gmeyer.MyQuestionnaire.service.QuestionnaireService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/questionnaires")
public class QuestionnaireController {

    private final QuestionnaireService questionnaireService;

    public QuestionnaireController(QuestionnaireService questionnaireService) {
        this.questionnaireService = questionnaireService;
    }

    @PostMapping
    public ResponseEntity<QuestionnaireDTO> create(@RequestBody QuestionnaireDTO questionnaireDTO) {
        return ResponseEntity.ok(questionnaireService.create(questionnaireDTO));
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuestionnaireDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(questionnaireService.getById(id));
    }

    @GetMapping
    public ResponseEntity<List<QuestionnaireDTO>> findAll() {
        return ResponseEntity.ok(questionnaireService.findAll());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<QuestionnaireDTO>> findByUser(@PathVariable Integer userId) {
        return ResponseEntity.ok(questionnaireService.findByUser(userId));
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<QuestionnaireDTO>> findByCategory(@PathVariable Integer categoryId) {
        return ResponseEntity.ok(questionnaireService.findByCategory(categoryId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<QuestionnaireDTO> update(@PathVariable Integer id, @RequestBody QuestionnaireDTO questionnaireDTO) {
        return ResponseEntity.ok(questionnaireService.update(id, questionnaireDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        questionnaireService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/complete")
    public ResponseEntity<QuestionnaireCompletDTO> createComplete(@RequestBody QuestionnaireCompletDTO questionnaireCompletDTO) {
        return ResponseEntity.ok(questionnaireService.createComplete(questionnaireCompletDTO));
    }

    @GetMapping("/{id}/complete")
    public ResponseEntity<QuestionnaireCompletDTO> getCompleteById(@PathVariable Integer id) {
        return ResponseEntity.ok(questionnaireService.getCompleteById(id));
    }
}
