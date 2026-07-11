package com.example.miniquestionnaire.dto;

import java.util.Map;

public record AnswerRequest(
        Map<Long, String> answers
) {
}
