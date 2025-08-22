package ReferenceType;

public class Geeta {
    private String course;
    private int fees;

    public Geeta() {
    }

    public Geeta(String course, int fees) {
        this.course = course;
        this.fees = fees;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public int getFees() {
        return fees;
    }

    public void setFees(int fees) {
        this.fees = fees;
    }
}
