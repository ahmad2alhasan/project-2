
package Visitor;
public class DataExporterVisitor implements CourseElementVisitor {
    @Override
    public void visitVideo(VideoItem video) {
        System.out.println("[EXPORT XML] <video><title>" + video.getTitle() + "</title><duration>" + video.getDurationInMinutes() + "</duration></video>");
    }

    @Override
    public void visitPDF(PdfItem pdf) {
        System.out.println("[EXPORT XML] <pdf><title>" + pdf.getTitle() + "</title><pages>" + pdf.getPageCount() + "</pages></pdf>");
    }

    @Override
    public void visitQuiz(QuizItem quiz) {
        System.out.println("[EXPORT XML] <quiz><title>" + quiz.getTitle() + "</title><questions>" + quiz.getQuestionCount() + "</questions></quiz>");
    }
}