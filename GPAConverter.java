import java.util.Scanner;

public class GPAConverter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your GPA (0.0 to 4.0): ");
        double gpa = scanner.nextDouble();
        if (gpa < 0.0 || gpa > 4.0) {
            System.out.println("Error: Invalid GPA! Please enter a value between 0.0 and 4.0");
        } else {

            String grade;
            String description;

            if (gpa >= 3.7) {
                grade = "A+";
                description = "Excellent";
            } else if (gpa >= 3.3) {
                grade = "A";
                description = "Excellent";
            } else if (gpa >= 3.0) {
                grade = "A-";
                description = "Very Good";
            } else if (gpa >= 2.7) {
                grade = "B+";
                description = "Good";
            } else if (gpa >= 2.3) {
                grade = "B";
                description = "Good";
            } else if (gpa >= 2.0) {
                grade = "B-";
                description = "Above Average";
            } else if (gpa >= 1.7) {
                grade = "C+";
                description = "Average";
            } else if (gpa >= 1.3) {
                grade = "C";
                description = "Average";
            } else if (gpa >= 1.0) {
                grade = "C-";
                description = "Below Average";
            } else {
                grade = "F";
                description = "Fail";
            }

            System.out.println("==============================");
            System.out.printf("GPA         : %.2f%n", gpa);
            System.out.println("Grade       : " + grade);
            System.out.println("Remark      : " + description);
            System.out.println("==============================");
        }

        scanner.close();
    }
}