package pl.michalsnella.quizai.cli;

import org.springframework.stereotype.Component;
import pl.michalsnella.quizai.model.Quiz;
import pl.michalsnella.quizai.model.QuizItem;
import pl.michalsnella.quizai.model.UserAnswer;
import pl.michalsnella.quizai.util.ConsoleUtils;

import java.util.List;

/**
 * Wyświetla podsumowanie quizu wraz ze szczegółami wszystkich pytań.
 */
@Component
public class SummaryPrinter {

    public void printSummary(Quiz quiz) {
        int total = quiz.getQuestions().size();
        int correctCount = quiz.getCorrectAnswersCount();

        System.out.println("======================================");
        System.out.println("          PODSUMOWANIE QUIZU          ");
        System.out.println("======================================");
        System.out.println("Twój wynik: "
                + ConsoleUtils.GREEN + correctCount + ConsoleUtils.RESET
                + " / " + total);
        System.out.println();

        List<QuizItem> questions = quiz.getQuestions();
        List<UserAnswer> answers = quiz.getUserAnswers();

        for (int i = 0; i < questions.size(); i++) {
            QuizItem q = questions.get(i);
            UserAnswer ua = answers.get(i);

            boolean correct = ua.isCorrect();
            String mark = correct ? ConsoleUtils.GREEN + "✅" + ConsoleUtils.RESET
                    : ConsoleUtils.RED + "❌" + ConsoleUtils.RESET;

            System.out.println("--------------------------------------");
            System.out.println("Pytanie " + (i + 1) + ": " + q.getQuestion());
            System.out.println("a) " + q.getA());
            System.out.println("b) " + q.getB());
            System.out.println("c) " + q.getC());
            System.out.println("d) " + q.getD());
            System.out.println();

            System.out.println("Twoja odpowiedź: "
                    + ua.getUserAnswer()
                    + "    Poprawna odpowiedź: "
                    + ua.getCorrectAnswer());
            System.out.println("Wynik: " + mark);
        }

        System.out.println("--------------------------------------");
    }
}
