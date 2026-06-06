package Visitor;
import java.util.ArrayList;
import java.util.List;
public class VisitorMain {
    public static void main(String[] args) {
        System.out.println("--- Testing Visitor Pattern ---");

        
        List<ICourseElement> courseContents = new ArrayList<>();
        courseContents.add(new VideoItem("Introduction to OOP", 45.5, 20));
        courseContents.add(new PdfItem("Design Patterns Cheat Sheet", 4.2, 12));
        courseContents.add(new QuizItem("Midterm Exam", 15));

        
        System.out.println("\n--- Executing Content Analytics Tool ---");
        ContentAnalyticsVisitor analytics = new ContentAnalyticsVisitor();
        for (ICourseElement element : courseContents) {
            element.accept(analytics);
        }
        analytics.printReport(); // Output aggregated figures

        
        System.out.println("\n--- Executing Data Export Tool ---");
        DataExporterVisitor exporter = new DataExporterVisitor();
        for (ICourseElement element : courseContents) {
            element.accept(exporter);
        }
    }
}
