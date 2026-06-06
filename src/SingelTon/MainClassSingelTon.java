package SingelTon;

public class MainClassSingelTon {
    
        public static void main(String[] args) {
        System.out.println("--- Testing Singleton Pattern ---");

        SystemLogManager logger1 = SystemLogManager.getInstance();
        logger1.logActivity(101, "Student logged into the platform");

        SystemLogManager logger2 = SystemLogManager.getInstance();
        logger2.logActivity(202, "Teacher uploaded a new video lecture");

       
        if (logger1 == logger2) {
            System.out.println("\n TEST SUCCESS: logger1 and logger2 point to the exact same instance in memory!");
        } else {
            System.out.println("TEST FAILED: Duplicate instances were created.");
        }
    }
    
}
