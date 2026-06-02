import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);

        System.out.print("Enter the marks obtained (0-100): ");
        int marks = reader.nextInt();

        // determine grade based on mark range
        char grade;
        if (marks >= 90) {
            grade = 'A';
        } else if (marks >= 75) {
            grade = 'B';
        } else if (marks >= 60) {
            grade = 'C';
        } else if (marks >= 45) {
            grade = 'D';
        } else {
            grade = 'F';
        }

        System.out.println("Marks: " + marks + " --> Grade: " + grade);

        // feedback message using switch
        String feedback;
        switch (grade) {
            case 'A': feedback = "Excellent work!"; break;
            case 'B': feedback = "Good job!"; break;
            case 'C': feedback = "Fair effort."; break;
            case 'D': feedback = "Needs improvement."; break;
            case 'F': feedback = "Better luck next time."; break;
            default:  feedback = "Invalid grade."; break;
        }
        System.out.println("Feedback: " + feedback);

        reader.close();
    }
}
