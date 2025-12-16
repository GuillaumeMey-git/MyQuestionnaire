package com.gmeyer.MyQuestionnaire.controller;

import com.gmeyer.MyQuestionnaire.DTO.ResponseDTO;
import com.gmeyer.MyQuestionnaire.service.ResponseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/responses")
public class ResponseController {

    private final ResponseService responseService;

    public ResponseController(ResponseService responseService) {
        this.responseService = responseService;
    }

    @PostMapping
    public ResponseEntity<ResponseDTO> create(@RequestBody ResponseDTO responseDTO) {
        return ResponseEntity.ok(responseService.create(responseDTO));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(responseService.getById(id));
    }

    @GetMapping("/question/{questionId}")
    public ResponseEntity<List<ResponseDTO>> findByQuestion(@PathVariable Integer questionId) {
        return ResponseEntity.ok(responseService.findByQuestion(questionId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseDTO> update(@PathVariable Integer id, @RequestBody ResponseDTO responseDTO) {
        return ResponseEntity.ok(responseService.update(id, responseDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        responseService.delete(id);
        return ResponseEntity.noContent().build();
    }
}