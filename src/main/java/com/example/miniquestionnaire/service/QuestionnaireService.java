package com.example.miniquestionnaire.service;

import com.example.miniquestionnaire.dto.AnswerRequest;
import com.example.miniquestionnaire.dto.Question;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class QuestionnaireService {

    private static final Logger log = LoggerFactory.getLogger(QuestionnaireService.class);

    private final List<Question> questions = List.of(
            new Question(1, "Как вас зовут?"),
            new Question(2, "Какой язык программирования вы изучаете?"),
            new Question(3, "Сколько часов в неделю вы готовы уделять обучению?"),
            new Question(4, "Какой формат обучения вам удобнее?")
    );

    private final Map<UUID, SavedAnswers> savedAnswers = new ConcurrentHashMap<>();

    public List<Question> getQuestions() {
        log.info("Returning questionnaire questions, questionsCount={}", questions.size());
        return questions;
    }

    public UUID saveAnswers(AnswerRequest request) {
        UUID answerId = UUID.randomUUID();
        savedAnswers.put(answerId, new SavedAnswers(request.answers(), Instant.now()));
        int answersCount = request.answers() == null ? 0 : request.answers().size();
        log.info("Saved questionnaire answers, answerId={}, answersCount={}", answerId, answersCount);
        return answerId;
    }

    public Map<UUID, SavedAnswers> getSavedAnswers() {
        return Map.copyOf(savedAnswers);
    }

    public record SavedAnswers(
            Map<Long, String> answers,
            Instant createdAt
    ) {
    }
}
