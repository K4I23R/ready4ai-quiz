package pl.michalsnella.quizai.ai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

/**
 * Odpowiada za komunikację z modelem LLM przez Spring AI.
 * Zwraca surowego JSON-a z pytaniami quizu.
 */
@Component
public class AiClient {

    private final ChatClient chatClient;

    private static final String MAIN_PROMPT_TEMPLATE = """
            Jesteś twórcą quizów edukacyjnych. Wygeneruj dokładnie 10 pytań jednokrotnego wyboru po polsku na temat: "%s".
            Każde pytanie ma odpowiedzi a, b, c, d, z jedną poprawną odpowiedzią, oznaczoną w polu correct_answer.
            Pytania mają zróżnicowany poziom trudności (łatwe, średnie, trudne).
            Nie generuj treści nieodpowiednich dla uczniów, unikaj tematów kontrowersyjnych.
            Zwróć wyłącznie czysty JSON zgodny z poniższą strukturą (bez dodatkowego tekstu przed ani po JSON):
            [
              {
                "question": "...",
                "a": "...",
                "b": "...",
                "c": "...",
                "d": "...",
                "correct_answer": "a|b|c|d"
              }
            ]
            
            Wymagania twarde:
            - lista ma zawierać dokładnie 10 elementów,
            - każde z pól question, a, b, c, d jest niepuste,
            - correct_answer ma wartość "a", "b", "c" lub "d",
            - nie dodawaj żadnych innych pól.
            """;

    private static final String RETRY_PROMPT = """
            Poprzednia odpowiedź nie spełnia wymagań formatu.
            Zwróć wyłącznie poprawny JSON: listę 10 obiektów z polami question, a, b, c, d, correct_answer ("a", "b", "c", "d").
            Żadnego innego tekstu ani pól.
            """;

    public AiClient(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    /**
     * Pierwsze wywołanie modelu - główny prompt z tematem.
     */
    public String generateInitialQuizJson(String topic) {
        String prompt = MAIN_PROMPT_TEMPLATE.formatted(topic);
        return callModel(prompt);
    }

    /**
     * Retry z dodatkowymi instrukcjami, że poprzednia odpowiedź była niepoprawna.
     */
    public String generateRetryQuizJson() {
        return callModel(RETRY_PROMPT);
    }

    private String callModel(String prompt) {
        return chatClient
                .prompt()
                .user(prompt)
                .call()
                .content();
    }
}
