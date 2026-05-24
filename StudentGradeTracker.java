import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> studentNames = new ArrayList<>();
        ArrayList<Integer> studentMarks = new ArrayList<>();

        System.out.println("===== STUDENT GRADE TRACKER =====");

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        // Input student data
        for (int i = 0; i < n; i++) {

            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter name: ");
            String name = sc.nextLine();

            System.out.print("Enter marks: ");
            int marks = sc.nextInt();
            sc.nextLine();

            studentNames.add(name);
            studentMarks.add(marks);
        }

        // Calculate statistics
        int total = 0;
        int highest = studentMarks.get(0);
        int lowest = studentMarks.get(0);

        for (int mark : studentMarks) {
            total += mark;

            if (mark > highest) {
                highest = mark;
            }

            if (mark < lowest) {
                lowest = mark;
            }
        }

        double average = (double) total / n;

        // Display report
        System.out.println("\n===== SUMMARY REPORT =====");

        System.out.printf("%-20s %-10s %-10s%n", "Student Name", "Marks", "Grade");

        for (int i = 0; i < n; i++) {
            int marks = studentMarks.get(i);

            String grade;

            if (marks >= 90) {
                grade = "A";
            } else if (marks >= 75) {
                grade = "B";
            } else if (marks >= 60) {
                grade = "C";
            } else if (marks >= 40) {
                grade = "D";
            } else {
                grade = "F";
            }

            System.out.printf("%-20s %-10d %-10s%n",
                    studentNames.get(i), marks, grade);
        }

        System.out.println("\nStatistics:");
        System.out.println("Average Score : " + average);
        System.out.println("Highest Score : " + highest);
        System.out.println("Lowest Score  : " + lowest);

        sc.close();
    }
}