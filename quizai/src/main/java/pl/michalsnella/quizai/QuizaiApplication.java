package pl.michalsnella.quizai;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.beans.factory.annotation.Autowired;
import pl.michalsnella.quizai.cli.ConsoleApp;

import java.util.Scanner;

@SpringBootApplication
public class QuizaiApplication implements CommandLineRunner {

    private final ConsoleApp consoleApp;

    @Autowired
    public QuizaiApplication(ConsoleApp consoleApp) {
        this.consoleApp = consoleApp;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("======================================");
        System.out.println("    Witaj w QuizAI CLI (Spring AI)    ");
        System.out.println("======================================");
        System.out.println();

        // Pobranie klucza API
        String apiKey;
        do {
            System.out.print("Podaj klucz API (OpenAI): ");
            apiKey = scanner.nextLine().trim();
            if (apiKey.isEmpty()) {
                System.out.println("Klucz API nie może być pusty. Spróbuj ponownie.");
            }
        } while (apiKey.isEmpty());

        // Pobranie nazwy modelu
        String model;
        do {
            System.out.print("Podaj nazwę modelu (np. gpt-4.1-mini): ");
            model = scanner.nextLine().trim();
            if (model.isEmpty()) {
                System.out.println("Nazwa modelu nie może być pusta. Spróbuj ponownie.");
            }
        } while (model.isEmpty());

        // Nadpisanie konfiguracji Spring AI w runtime:
        System.setProperty("spring.ai.openai.api-key", apiKey);
        System.setProperty("spring.ai.openai.chat.options.model", model);

        SpringApplication.run(QuizaiApplication.class, args);
    }

    @Override
    public void run(String... args) {
        consoleApp.start();
    }
}
