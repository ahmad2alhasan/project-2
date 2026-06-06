package Visitor;


public interface ICourseElement {
    
    void accept(CourseElementVisitor visitor);
}
