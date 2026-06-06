
package Decorator;



public abstract class CourseDecorator implements ICourseComponent {
   
    protected ICourseComponent wrappedCourse;

    public CourseDecorator(ICourseComponent courseToWrap) {
        this.wrappedCourse = courseToWrap;
    }

    @Override
    public String getDescription() {
        return wrappedCourse.getDescription();
    }

    @Override
    public double getCost() {
        return wrappedCourse.getCost();
    }
}