
package Strategy;


public class NumericGrading implements GradingStrategy {
    @Override
    public String calculateGrade(double score) {
        if (score >= 90) return "Grade: A (Excellent)";
        if (score >= 75) return "Grade: B (Good)";
        if (score >= 50) return "Grade: C (Pass)";
        return "Grade: F (Fail)";
    }
}

