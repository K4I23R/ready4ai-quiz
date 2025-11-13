package pl.michalsnella.quizai.service;

import org.springframework.stereotype.Service;
import pl.michalsnella.quizai.ai.AiClient;
import pl.michalsnella.quizai.model.Quiz;
import pl.michalsnella.quizai.model.QuizItem;

import java.util.List;

/**
 * Orkiestracja: wywołanie AiClient, walidacja JSON, budowa obiektu Quiz.
 */
@Service
public class QuizService {

    private final AiClient aiClient;
    private final ValidationService validationService;

    private static final int MAX_ATTEMPTS = 3;

    public QuizService(AiClient aiClient, ValidationService validationService) {
        this.aiClient = aiClient;
        this.validationService = validationService;
    }

    public Quiz generateQuiz(String topic) {
        String json = null;
        List<QuizItem> items = null;
        int attempt = 0;
        Exception lastException = null;

        while (attempt < MAX_ATTEMPTS) {
            attempt++;
            try {
                if (attempt == 1) {
                    json = aiClient.generateInitialQuizJson(topic);
                } else {
                    json = aiClient.generateRetryQuizJson();
                }
                items = validationService.parseAndValidate(json);
                // jeśli tu doszliśmy - sukces
                return new Quiz(items);
            } catch (Exception e) {
                lastException = e;
                System.out.println("Błąd walidacji JSON z modelu (próba " + attempt + "): " + e.getMessage());
            }
        }

        throw new RuntimeException(
                "Nie udało się wygenerować poprawnego quizu po " + MAX_ATTEMPTS + " próbach.",
                lastException);
    }
}
