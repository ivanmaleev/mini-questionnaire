package com.example.miniquestionnaire.controller;

import com.example.miniquestionnaire.dto.AnswerRequest;
import com.example.miniquestionnaire.dto.Question;
import com.example.miniquestionnaire.service.QuestionnaireService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
public class QuestionnaireRestController {

    private final QuestionnaireService questionnaireService;

    public QuestionnaireRestController(QuestionnaireService questionnaireService) {
        this.questionnaireService = questionnaireService;
    }

    @GetMapping("/questions")
    public List<Question> getQuestions() {
        return questionnaireService.getQuestions();
    }

    @PostMapping("/answers")
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, UUID> saveAnswers(@RequestBody AnswerRequest request) {
        UUID answerId = questionnaireService.saveAnswers(request);
        return Map.of("id", answerId);
    }
}
