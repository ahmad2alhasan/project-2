
package Strategy;

public class CurveGrading implements GradingStrategy {
    @Override
    public String calculateGrade(double score) {
        double curvedScore = score + 10; 
        if (curvedScore > 100) curvedScore = 100;
        
        System.out.print("[Curve Applied! Original: " + score + ", Curved: " + curvedScore + "] -> ");
        return (curvedScore >= 50) ? "Grade: PASS (with Curve)" : "Grade: FAIL";
    }
}