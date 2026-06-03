package Exercise32;

// plain model class representing a student entity
public class Student {

    private int rollNumber;
    private String name;
    private String course;
    private double marks;

    // default constructor
    public Student() {
    }

    // parameterized constructor
    public Student(int rollNumber, String name, String course, double marks) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.course = course;
        this.marks = marks;
    }

    // getters and setters
    public int getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(int rollNumber) {
        this.rollNumber = rollNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    @Override
    public String toString() {
        return String.format("Student{roll=%d, name='%s', course='%s', marks=%.2f}",
                rollNumber, name, course, marks);
    }
}
