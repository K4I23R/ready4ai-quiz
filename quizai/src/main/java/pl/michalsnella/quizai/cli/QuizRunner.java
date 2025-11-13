package pl.michalsnella.quizai.cli;

import org.springframework.stereotype.Component;
import pl.michalsnella.quizai.model.Quiz;
import pl.michalsnella.quizai.model.QuizItem;
import pl.michalsnella.quizai.model.UserAnswer;
import pl.michalsnella.quizai.util.ConsoleUtils;

import java.util.List;

/**
 * Przeprowadza quiz: zadaje pytania, zbiera odpowiedzi, zapisuje wynik w obiekcie Quiz.
 */
@Component
public class QuizRunner {

    private final InputHandler inputHandler;

    public QuizRunner(InputHandler inputHandler) {
        this.inputHandler = inputHandler;
    }

    public void runQuiz(Quiz quiz) {
        List<QuizItem> questions = quiz.getQuestions();
        int total = questions.size();

        for (int i = 0; i < total; i++) {
            QuizItem item = questions.get(i);

            ConsoleUtils.printSeparator();
            System.out.println("Pytanie " + (i + 1) + " / " + total);
            System.out.println(item.getQuestion());
            System.out.println("a) " + item.getA());
            System.out.println("b) " + item.getB());
            System.out.println("c) " + item.getC());
            System.out.println("d) " + item.getD());
            System.out.println();

            String userAnswer = inputHandler.askForAnswer(); // gwarantuje a..d, lowercase
            boolean correct = userAnswer.equals(item.getCorrectAnswer().toLowerCase());

            UserAnswer ua = new UserAnswer(i, userAnswer, item.getCorrectAnswer().toLowerCase(), correct);
            quiz.addUserAnswer(ua);
        }
        ConsoleUtils.printSeparator();
    }
}
