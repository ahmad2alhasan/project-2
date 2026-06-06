package ObserverPattern;

public class Student implements Observer {
    private int id;
    private String name;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

  
    @Override
    public void update(String message) {
        System.out.println("[Notification] - Hello Student " + name + " (ID: " + id + ")! New update: " + message);
    }
}
