package pl.michalsnella.quizai.cli;

import org.springframework.stereotype.Component;
import pl.michalsnella.quizai.model.Quiz;
import pl.michalsnella.quizai.service.QuizService;
import pl.michalsnella.quizai.util.ConsoleUtils;

/**
 * Główna pętla CLI: temat quizu -> generowanie -> przeprowadzenie -> podsumowanie -> N/Z.
 */
@Component
public class ConsoleApp {

    private final InputHandler inputHandler;
    private final QuizService quizService;
    private final QuizRunner quizRunner;
    private final SummaryPrinter summaryPrinter;

    public ConsoleApp(InputHandler inputHandler,
                      QuizService quizService,
                      QuizRunner quizRunner,
                      SummaryPrinter summaryPrinter) {
        this.inputHandler = inputHandler;
        this.quizService = quizService;
        this.quizRunner = quizRunner;
        this.summaryPrinter = summaryPrinter;
    }

    public void start() {
        boolean running = true;

        ConsoleUtils.printSeparator();
        System.out.println("QuizAI CLI – generowanie quizów z pomocą AI");
        ConsoleUtils.printSeparator();
        System.out.println();

        while (running) {
            String topic = inputHandler.askForTopic();

            System.out.println();
            System.out.println("Generuję quiz na temat: \"" + topic + "\" ...");
            Quiz quiz = quizService.generateQuiz(topic);
            System.out.println("Quiz wygenerowany. Zaczynamy!");
            System.out.println();

            quizRunner.runQuiz(quiz);
            System.out.println();
            summaryPrinter.printSummary(quiz);

            char action = inputHandler.askForNextAction();
            if (action == 'z') {
                running = false;
            }
        }

        System.out.println("Dziękuję za skorzystanie z QuizAI CLI. Do zobaczenia!");
    }
}
