package Exercise39;

// simple class with fields that we will inspect via reflection
public class Student {

    private String firstName;
    private String lastName;
    private int rollId;
    protected double gpa;
    public String department;

    public Student() {
    }

    public Student(String firstName, String lastName, int rollId) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.rollId = rollId;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    private double computeScholarshipEligibility() {
        if (gpa >= 3.5) {
            return 5000.0;
        } else if (gpa >= 3.0) {
            return 2500.0;
        }
        return 0.0;
    }

    protected void updateGpa(double newGpa) {
        this.gpa = newGpa;
    }

    @Override
    public String toString() {
        return "Student [rollId=" + rollId + ", name=" + getFullName() + "]";
    }
}
