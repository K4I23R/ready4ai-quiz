package pl.michalsnella.quizai.service;

import org.springframework.stereotype.Service;
import pl.michalsnella.quizai.model.QuizItem;
import pl.michalsnella.quizai.util.JsonUtils;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Walidacja struktury JSON oraz danych quizu.
 */
@Service
public class ValidationService {

    public static class QuizValidationException extends RuntimeException {
        public QuizValidationException(String message) {
            super(message);
        }

        public QuizValidationException(String message, Throwable cause) {
            super(message, cause);
        }
    }

    /**
     * Parsuje JSON do listy QuizItem i waliduje:
     * - dokładnie 10 elementów,
     * - niepuste pola question, a, b, c, d,
     * - correct_answer ∈ {a,b,c,d},
     * - opcjonalnie: brak duplikatów pytań.
     */
    public List<QuizItem> parseAndValidate(String json) {
        List<QuizItem> items;
        try {
            items = JsonUtils.parseQuizItems(json);
        } catch (Exception e) {
            throw new QuizValidationException("Nie udało się sparsować JSON-a z quizem.", e);
        }

        if (items == null || items.size() != 10) {
            throw new QuizValidationException("Lista pytań musi zawierać dokładnie 10 elementów.");
        }

        Set<String> uniqueQuestions = new HashSet<>();
        int index = 0;
        for (QuizItem item : items) {
            if (item == null) {
                throw new QuizValidationException("Pytanie nr " + (index + 1) + " jest null.");
            }

            validateNonEmpty("question", item.getQuestion(), index);
            validateNonEmpty("a", item.getA(), index);
            validateNonEmpty("b", item.getB(), index);
            validateNonEmpty("c", item.getC(), index);
            validateNonEmpty("d", item.getD(), index);
            validateCorrectAnswer(item.getCorrectAnswer(), index);

            String normalizedQuestion = item.getQuestion().trim();
            if (!uniqueQuestions.add(normalizedQuestion)) {
                throw new QuizValidationException("Zduplikowane pytanie: \"" + normalizedQuestion + "\"");
            }

            index++;
        }

        return items;
    }

    private void validateNonEmpty(String fieldName, String value, int index) {
        if (value == null || value.trim().isEmpty()) {
            throw new QuizValidationException(
                    "Pole " + fieldName + " w pytaniu nr " + (index + 1) + " nie może być puste.");
        }
    }

    private void validateCorrectAnswer(String correctAnswer, int index) {
        if (correctAnswer == null) {
            throw new QuizValidationException(
                    "Pole correct_answer w pytaniu nr " + (index + 1) + " nie może być puste.");
        }
        String ca = correctAnswer.trim().toLowerCase();
        if (!ca.equals("a") && !ca.equals("b") && !ca.equals("c") && !ca.equals("d")) {
            throw new QuizValidationException(
                    "Pole correct_answer w pytaniu nr " + (index + 1)
                            + " musi być jedną z wartości: a, b, c, d.");
        }
    }
}
