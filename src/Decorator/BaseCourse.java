
package Decorator;

public class BaseCourse implements ICourseComponent {
    private String title;
    private double basePrice;

    public BaseCourse(String title, double basePrice) {
        this.title = title;
        this.basePrice = basePrice;
    }

    @Override
    public String getDescription() {
        return title + " (Core Content)";
    }

    @Override
    public double getCost() {
        return basePrice;
    }
}