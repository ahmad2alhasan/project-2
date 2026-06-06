
package Visitor;

public class PdfItem implements ICourseElement {
    private String title;
    private double sizeInMB;
    private int pageCount;

    public PdfItem(String title, double sizeInMB, int pageCount) {
        this.title = title;
        this.sizeInMB = sizeInMB;
        this.pageCount = pageCount;
    }

    public String getTitle() { return title; }
    public double getSizeInMB() { return sizeInMB; }
    public int getPageCount() { return pageCount; }

    @Override
    public void accept(CourseElementVisitor visitor) {
        visitor.visitPDF(this);
    }
}