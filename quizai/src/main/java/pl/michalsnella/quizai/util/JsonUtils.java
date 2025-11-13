package pl.michalsnella.quizai.util;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import pl.michalsnella.quizai.model.QuizItem;

import java.io.IOException;
import java.util.List;

/**
 * Pomocnicze metody do parsowania JSON.
 */
public class JsonUtils {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper()
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

    private JsonUtils() {
    }

    public static List<QuizItem> parseQuizItems(String json) throws IOException {
        return OBJECT_MAPPER.readValue(json, new TypeReference<List<QuizItem>>() {});
    }
}
