
package Visitor;

public class QuizItem implements ICourseElement {
    private String title;
    private int questionCount;

    public QuizItem(String title, int questionCount) {
        this.title = title;
        this.questionCount = questionCount;
    }

    public String getTitle() { return title; }
    public int getQuestionCount() { return questionCount; }

    @Override
    public void accept(CourseElementVisitor visitor) {
        visitor.visitQuiz(this);
    }
}