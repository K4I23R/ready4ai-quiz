package pl.michalsnella.quizai.util;

import org.junit.jupiter.api.Test;
import pl.michalsnella.quizai.model.QuizItem;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class JsonUtilsTest {

    @Test
    void parseValidJson_shouldReturnList() throws IOException {
        String json = """
                [
                  { "question": "Q1?", "a": "A1", "b": "B1", "c": "C1", "d": "D1", "correct_answer": "a" },
                  { "question": "Q2?", "a": "A2", "b": "B2", "c": "C2", "d": "D2", "correct_answer": "b" }
                ]
                """;

        List<QuizItem> items = JsonUtils.parseQuizItems(json);
        assertEquals(2, items.size());
        assertEquals("Q1?", items.get(0).getQuestion());
        assertEquals("a", items.get(0).getCorrectAnswer());
    }

    @Test
    void parseInvalidJson_shouldThrowIOException() {
        String json = "{ invalid json [ }";

        assertThrows(IOException.class, () -> JsonUtils.parseQuizItems(json));
    }
}
