
package Visitor;


public interface CourseElementVisitor {
    void visitVideo(VideoItem video);
    void visitPDF(PdfItem pdf);
    void visitQuiz(QuizItem quiz);
}