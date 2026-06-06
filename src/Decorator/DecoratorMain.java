
package Decorator;


public class DecoratorMain {
    
    public static void main(String[] args) {
        System.out.println("--- Testing Decorator Pattern ---");

      
        System.out.println("\n--- Student A Order ---");
        ICourseComponent course1 = new BaseCourse("Java Programming 101", 50.0);
        System.out.println("Items: " + course1.getDescription());
        System.out.println("Total Price: $" + course1.getCost());

        System.out.println("\n--- Student B Order ---");
        ICourseComponent course2 = new BaseCourse("Web Development BootCamp", 80.0);
        course2 = new CertificateDecorator(course2); 
        System.out.println("Items: " + course2.getDescription());
        System.out.println("Total Price: $" + course2.getCost());


        System.out.println("\n--- Student C Order ---");
        ICourseComponent course3 = new BaseCourse("Software Architecture Masterclass", 120.0);
        course3 = new CertificateDecorator(course3);       
        course3 = new DiscussionForumDecorator(course3); 
        System.out.println("Items: " + course3.getDescription());
        System.out.println("Total Price: $" + course3.getCost());
    }
    
}
