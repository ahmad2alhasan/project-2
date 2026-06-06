package Strategy;

public class PassFailGrading implements GradingStrategy {
    @Override
    public String calculateGrade(double score) {
        return (score >= 50) ? "Grade: PASS" : "Grade: FAIL";
    }
}
