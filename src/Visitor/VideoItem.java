
package Visitor;


public class VideoItem implements ICourseElement {
    private String title;
    private double sizeInMB;
    private int durationInMinutes;

    public VideoItem(String title, double sizeInMB, int durationInMinutes) {
        this.title = title;
        this.sizeInMB = sizeInMB;
        this.durationInMinutes = durationInMinutes;
    }

    public String getTitle() { return title; }
    public double getSizeInMB() { return sizeInMB; }
    public int getDurationInMinutes() { return durationInMinutes; }

    @Override
    public void accept(CourseElementVisitor visitor) {
        
        
        visitor.visitVideo(this);
    }
}