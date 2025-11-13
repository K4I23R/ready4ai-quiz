package pl.michalsnella.quizai.cli;

import org.springframework.stereotype.Component;

import java.util.Scanner;

/**
 * Odpowiada za odczyt i walidację wejścia użytkownika.
 */
@Component
public class InputHandler {

    private final Scanner scanner = new Scanner(System.in);

    public String askForTopic() {
        while (true) {
            System.out.print("Podaj temat quizu (max 40 znaków): ");
            String topic = scanner.nextLine();
            if (topic == null) {
                System.out.println("Temat nie może być pusty. Spróbuj ponownie.");
                continue;
            }
            topic = topic.trim();
            if (topic.isEmpty() || topic.length() > 40) {
                System.out.println("Temat musi mieć od 1 do 40 znaków. Spróbuj ponownie.");
                continue;
            }
            return topic;
        }
    }

    /**
     * Odczyt odpowiedzi na pytanie (a/b/c/d).
     */
    public String askForAnswer() {
        while (true) {
            System.out.print("Twoja odpowiedź (a/b/c/d): ");
            String answer = scanner.nextLine();
            if (answer == null) {
                System.out.println("Nieprawidłowa odpowiedź. Wpisz tylko a, b, c lub d.");
                continue;
            }
            answer = answer.trim();
            if (!answer.matches("(?i)[abcd]")) {
                System.out.println("Nieprawidłowa odpowiedź. Wpisz tylko a, b, c lub d.");
                continue;
            }
            return answer.toLowerCase();
        }
    }

    /**
     * Wybór akcji po zakończeniu quizu: Nowy/Zakończ.
     */
    public char askForNextAction() {
        while (true) {
            System.out.println();
            System.out.print("Co chcesz zrobić? [N] Nowy quiz  |  [Z] Zakończ : ");
            String line = scanner.nextLine();
            if (line == null || line.trim().isEmpty()) {
                System.out.println("Wpisz N (Nowy) lub Z (Zakończ).");
                continue;
            }
            char ch = Character.toLowerCase(line.trim().charAt(0));
            if (ch == 'n' || ch == 'z') {
                return ch;
            }
            System.out.println("Nieprawidłowa opcja. Wpisz N (Nowy) lub Z (Zakończ).");
        }
    }
}
