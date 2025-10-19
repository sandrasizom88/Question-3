import java.util.Scanner;

/**
 * A program to process the score, grade, and remark for a single student.
 */
public class SingleStudentGrader {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the student's score (out of 100): ");
        int score = scanner.nextInt();

        if (score < 0 || score > 100) {
            System.out.println("Invalid score. Please enter a value between 0 and 100.");
        } else {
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

            System.out.println("\n--- Result ---");
            System.out.println("Score   : " + score);
            System.out.println("Grade   : " + grade);
            System.out.println("Remark  : " + remark);
        }

        scanner.close();
    }
}