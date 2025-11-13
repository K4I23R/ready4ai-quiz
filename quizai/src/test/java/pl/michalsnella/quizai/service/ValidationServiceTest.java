package pl.michalsnella.quizai.service;

import org.junit.jupiter.api.Test;
import pl.michalsnella.quizai.model.QuizItem;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ValidationServiceTest {

    private final ValidationService validationService = new ValidationService();

    @Test
    void validJson_shouldPassValidation() {
        String json = """
                [
                  { "question": "Q1?", "a": "A1", "b": "B1", "c": "C1", "d": "D1", "correct_answer": "a" },
                  { "question": "Q2?", "a": "A2", "b": "B2", "c": "C2", "d": "D2", "correct_answer": "b" },
                  { "question": "Q3?", "a": "A3", "b": "B3", "c": "C3", "d": "D3", "correct_answer": "c" },
                  { "question": "Q4?", "a": "A4", "b": "B4", "c": "C4", "d": "D4", "correct_answer": "d" },
                  { "question": "Q5?", "a": "A5", "b": "B5", "c": "C5", "d": "D5", "correct_answer": "a" },
                  { "question": "Q6?", "a": "A6", "b": "B6", "c": "C6", "d": "D6", "correct_answer": "b" },
                  { "question": "Q7?", "a": "A7", "b": "B7", "c": "C7", "d": "D7", "correct_answer": "c" },
                  { "question": "Q8?", "a": "A8", "b": "B8", "c": "C8", "d": "D8", "correct_answer": "d" },
                  { "question": "Q9?", "a": "A9", "b": "B9", "c": "C9", "d": "D9", "correct_answer": "a" },
                  { "question": "Q10?", "a": "A10", "b": "B10", "c": "C10", "d": "D10", "correct_answer": "b" }
                ]
                """;

        List<QuizItem> items = validationService.parseAndValidate(json);
        assertEquals(10, items.size());
    }

    @Test
    void invalidSize_shouldThrow() {
        String json = """
                [
                  { "question": "Q1?", "a": "A1", "b": "B1", "c": "C1", "d": "D1", "correct_answer": "a" }
                ]
                """;

        assertThrows(ValidationService.QuizValidationException.class,
                () -> validationService.parseAndValidate(json));
    }

    @Test
    void invalidCorrectAnswer_shouldThrow() {
        String json = """
                [
                  { "question": "Q1?", "a": "A1", "b": "B1", "c": "C1", "d": "D1", "correct_answer": "x" },
                  { "question": "Q2?", "a": "A2", "b": "B2", "c": "C2", "d": "D2", "correct_answer": "b" },
                  { "question": "Q3?", "a": "A3", "b": "B3", "c": "C3", "d": "D3", "correct_answer": "c" },
                  { "question": "Q4?", "a": "A4", "b": "B4", "c": "C4", "d": "D4", "correct_answer": "d" },
                  { "question": "Q5?", "a": "A5", "b": "B5", "c": "C5", "d": "D5", "correct_answer": "a" },
                  { "question": "Q6?", "a": "A6", "b": "B6", "c": "C6", "d": "D6", "correct_answer": "b" },
                  { "question": "Q7?", "a": "A7", "b": "B7", "c": "C7", "d": "D7", "correct_answer": "c" },
                  { "question": "Q8?", "a": "A8", "b": "B8", "c": "C8", "d": "D8", "correct_answer": "d" },
                  { "question": "Q9?", "a": "A9", "b": "B9", "c": "C9", "d": "D9", "correct_answer": "a" },
                  { "question": "Q10?", "a": "A10", "b": "B10", "c": "C10", "d": "D10", "correct_answer": "b" }
                ]
                """;

        assertThrows(ValidationService.QuizValidationException.class,
                () -> validationService.parseAndValidate(json));
    }

    @Test
    void emptyField_shouldThrow() {
        String json = """
                [
                  { "question": "", "a": "A1", "b": "B1", "c": "C1", "d": "D1", "correct_answer": "a" },
                  { "question": "Q2?", "a": "A2", "b": "B2", "c": "C2", "d": "D2", "correct_answer": "b" },
                  { "question": "Q3?", "a": "A3", "b": "B3", "c": "C3", "d": "D3", "correct_answer": "c" },
                  { "question": "Q4?", "a": "A4", "b": "B4", "c": "C4", "d": "D4", "correct_answer": "d" },
                  { "question": "Q5?", "a": "A5", "b": "B5", "c": "C5", "d": "D5", "correct_answer": "a" },
                  { "question": "Q6?", "a": "A6", "b": "B6", "c": "C6", "d": "D6", "correct_answer": "b" },
                  { "question": "Q7?", "a": "A7", "b": "B7", "c": "C7", "d": "D7", "correct_answer": "c" },
                  { "question": "Q8?", "a": "A8", "b": "B8", "c": "C8", "d": "D8", "correct_answer": "d" },
                  { "question": "Q9?", "a": "A9", "b": "B9", "c": "C9", "d": "D9", "correct_answer": "a" },
                  { "question": "Q10?", "a": "A10", "b": "B10", "c": "C10", "d": "D10", "correct_answer": "b" }
                ]
                """;

        assertThrows(ValidationService.QuizValidationException.class,
                () -> validationService.parseAndValidate(json));
    }
}
