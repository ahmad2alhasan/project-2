package ObserverPattern;

import java.util.ArrayList;
import java.util.List;

public class Course implements Subject {
    private String courseName;
    private List<Observer> observers = new ArrayList<>();

    public Course(String courseName) {
        this.courseName = courseName;
    }

    @Override
    public void attach(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void detach(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String message) {
        for (Observer observer : observers) {
            observer.update(message);
        }
    }

    public void uploadContent(String contentTitle) {
        String alertMessage = "New content published in [" + courseName + "]: '" + contentTitle + "'";
        System.out.println("\n[Course System] - Teacher successfully uploaded: " + contentTitle);
 
        notifyObservers(alertMessage);
    }
}