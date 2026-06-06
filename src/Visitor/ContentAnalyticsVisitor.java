
package Visitor;

public class ContentAnalyticsVisitor implements CourseElementVisitor {
    private double totalSize = 0;
    private int totalDuration = 0;

    @Override
    public void visitVideo(VideoItem video) {
        totalSize += video.getSizeInMB();
        totalDuration += video.getDurationInMinutes();
    }

    @Override
    public void visitPDF(PdfItem pdf) {
        totalSize += pdf.getSizeInMB();
    }

    @Override
    public void visitQuiz(QuizItem quiz) {
        
    }

    public void printReport() {
        System.out.println("[Analytics Report] Total Storage Size: " + totalSize + " MB | Total Video Runtime: " + totalDuration + " mins");
    }
}