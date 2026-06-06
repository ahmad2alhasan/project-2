
package Decorator;


public class CertificateDecorator extends CourseDecorator {
    
    public CertificateDecorator(ICourseComponent courseToWrap) {
        super(courseToWrap);
    }

    @Override
    public String getDescription() {
        
        return wrappedCourse.getDescription() + " + Verified Certificate";
    }

    @Override
    public double getCost() {
        
        return wrappedCourse.getCost() + 25.0; // Extra $25 for the certificate
    }
}
