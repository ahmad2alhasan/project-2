package ObserverPattern;

public class ObserverMain {
    public static void main(String[] args) {
        System.out.println("--- Testing Observer Pattern ---");

        Course designPatternsCourse = new Course("Design Patterns 101");

        Student student1 = new Student(1, "Ahmad");
        Student student2 = new Student(2, "Sara");

        designPatternsCourse.attach(student1);
        designPatternsCourse.attach(student2);

        designPatternsCourse.uploadContent("Lecture 2: Observer Pattern Implementation");
   
        designPatternsCourse.detach(student1);
        
        designPatternsCourse.uploadContent("Quiz 1: Singleton and Observer Patterns");
    }
}

