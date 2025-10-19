import java.util.Scanner;

/**
 * A program to automate the grading process for 5 A-level students
 * at Bukoto Comprehensive School and provide a summary.
 */
public class MultipleStudentGrader {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] gradeCounts = new int[10];
        final int TOTAL_STUDENTS = 5;
        int studentCounter = 1;

        System.out.println("--- Student Grading System (5 Students) ---");

        while (studentCounter <= TOTAL_STUDENTS) {
            System.out.print("\nEnter score for student " + studentCounter + ": ");
            int score = scanner.nextInt();

            if (score < 0 || score > 100) {
                System.out.println("Invalid score. Please enter a value between 0 and 100.");
                continue; 
            }

            int grade;
            String remark;

            if (score >= 80) {
                grade = 1;
                remark = "Distinction";
            } else if (score >= 75) {
                grade = 2;
                remark = "Distinction";
            } else if (score >= 66) {
                grade = 3;
                remark = "Credit";
            } else if (score >= 60) {
                grade = 4;
                remark = "Credit";
            } else if (score >= 50) {
                grade = 5;
                remark = "Credit";
            } else if (score >= 45) {
                grade = 6;
                remark = "Credit";
            } else if (score >= 35) {
                grade = 7;
                remark = "Pass";
            } else if (score >= 30) {
                grade = 8;
                remark = "Pass";
            } else {
                grade = 9;
                remark = "Fail";
            }

            System.out.println(" -> Result: Grade " + grade + " (" + remark + ")");

            gradeCounts[grade]++;
 
            studentCounter++;
        }

        System.out.println("\n------------------------------------");
        System.out.println("--- Overall Grading Summary ---");
        System.out.println("------------------------------------");

        // ii) After all entries, display a summary
        for (int i = 1; i < gradeCounts.length; i++) {
            System.out.println("Total students with Grade " + i + ": " + gradeCounts[i]);
        }

        scanner.close();
    }
}