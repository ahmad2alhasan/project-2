package Strategy;


public class Course {
    private String courseName;
    private GradingStrategy gradingStrategy;

    public Course(String courseName, GradingStrategy defaultStrategy) {
        this.courseName = courseName;
        this.gradingStrategy = defaultStrategy; 
    }


    public void setGradingStrategy(GradingStrategy gradingStrategy) {
        this.gradingStrategy = gradingStrategy;
        System.out.println("\n[System] - Grading policy for '" + courseName + "' successfully changed!");
    }

   
    public void evaluateStudentScore(String studentName, double score) {
        String finalGrade = gradingStrategy.calculateGrade(score);
        System.out.println("Student: " + studentName + " | Score: " + score + " | Result -> " + finalGrade);
    }
}