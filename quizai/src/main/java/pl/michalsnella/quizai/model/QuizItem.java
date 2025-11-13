package pl.michalsnella.quizai.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Pojedyncze pytanie w quizie.
 */
public class QuizItem {

    private String question;
    private String a;
    private String b;
    private String c;
    private String d;

    @JsonProperty("correct_answer")
    private String correctAnswer;

    public QuizItem() {
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getA() {
        return a;
    }

    public void setA(String a) {
        this.a = a;
    }

    public String getB() {
        return b;
    }

    public void setB(String b) {
        this.b = b;
    }

    public String getC() {
        return c;
    }

    public void setC(String c) {
        this.c = c;
    }

    public String getD() {
        return d;
    }

    public void setD(String d) {
        this.d = d;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public void setCorrectAnswer(String correctAnswer) {
        this.correctAnswer = correctAnswer;
    }
}
