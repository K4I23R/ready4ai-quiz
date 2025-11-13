package pl.michalsnella.quizai.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Cały quiz: lista pytań oraz odpowiedzi użytkownika.
 */
public class Quiz {

    private final List<QuizItem> questions;
    private final List<UserAnswer> userAnswers = new ArrayList<>();

    public Quiz(List<QuizItem> questions) {
        this.questions = questions;
    }

    public List<QuizItem> getQuestions() {
        return questions;
    }

    public List<UserAnswer> getUserAnswers() {
        return userAnswers;
    }

    public void addUserAnswer(UserAnswer userAnswer) {
        this.userAnswers.add(userAnswer);
    }

    public int getCorrectAnswersCount() {
        int count = 0;
        for (UserAnswer ua : userAnswers) {
            if (ua.isCorrect()) {
                count++;
            }
        }
        return count;
    }
}
