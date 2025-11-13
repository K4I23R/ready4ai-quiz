package pl.michalsnella.quizai.model;

/**
 * Odpowiedź użytkownika na jedno pytanie.
 */
public class UserAnswer {

    private int questionIndex;      // 0..9
    private String userAnswer;      // "a".."d"
    private String correctAnswer;   // "a".."d"
    private boolean correct;

    public UserAnswer() {
    }

    public UserAnswer(int questionIndex, String userAnswer, String correctAnswer, boolean correct) {
        this.questionIndex = questionIndex;
        this.userAnswer = userAnswer;
        this.correctAnswer = correctAnswer;
        this.correct = correct;
    }

    public int getQuestionIndex() {
        return questionIndex;
    }

    public void setQuestionIndex(int questionIndex) {
        this.questionIndex = questionIndex;
    }

    public String getUserAnswer() {
        return userAnswer;
    }

    public void setUserAnswer(String userAnswer) {
        this.userAnswer = userAnswer;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public void setCorrectAnswer(String correctAnswer) {
        this.correctAnswer = correctAnswer;
    }

    public boolean isCorrect() {
        return correct;
    }

    public void setCorrect(boolean correct) {
        this.correct = correct;
    }
}
