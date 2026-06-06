package Decorator;


public class DiscussionForumDecorator extends CourseDecorator {

    public DiscussionForumDecorator(ICourseComponent courseToWrap) {
        super(courseToWrap);
    }

    @Override
    public String getDescription() {
        return wrappedCourse.getDescription() + " + Premium Discussion Forum Access";
    }

    @Override
    public double getCost() {
        return wrappedCourse.getCost() + 15.0; 
    }
}
