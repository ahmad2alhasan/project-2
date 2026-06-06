package Strategy;


public class StartegyMain {
        public static void main(String[] args) {
        System.out.println("--- Testing Strategy Pattern ---");
      
        Course mathCourse = new Course("Advanced Mathematics", new NumericGrading());

        System.out.println("\n--- Using Numeric Grading Strategy ---");
        mathCourse.evaluateStudentScore("John", 82.0);
        mathCourse.evaluateStudentScore("Alice", 45.0);

        mathCourse.setGradingStrategy(new PassFailGrading());
        
        System.out.println("\n--- Using Pass/Fail Grading Strategy ---");
        mathCourse.evaluateStudentScore("John", 82.0);
        mathCourse.evaluateStudentScore("Alice", 45.0);

        mathCourse.setGradingStrategy(new CurveGrading());
        
        System.out.println("\n--- Using Curve Grading Strategy ---");
        mathCourse.evaluateStudentScore("John", 82.0);
        mathCourse.evaluateStudentScore("Alice", 45.0);
    }
}
