import java.util.Scanner;
public class StudentPerformanceManagementSystem
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int SUBJECTS = 3;

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        int[] studentIDS = new int[n];
        String[] studentNames = new String[n];
        double[][] studentMarks = new double[n][SUBJECTS];
        double[] averageMarks = new double[n];
        char[] studentGrades = new char[n];

        double sumOfMarks = 0;
        double highestMark = 0;
        int topRow = 0;
        int passedStudents = 0;
        int failedStudents = 0;

        for (int i = 0; i < n; i++) {
            System.out.println("\nStudent " + (i + 1) + " of " + n);

            System.out.print("Enter Student ID: ");
            studentIDS [i] = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine().trim();
            studentNames [i] = Character.toUpperCase(name.charAt(0)) + name.substring(1).toLowerCase();

            int total = 0;
            boolean allMarksCorrect = true;
            for (int j = 0; j < SUBJECTS; j++) {
                System.out.print("Subject " + (j + 1) + " mark: ");
                studentMarks [i][j] = sc.nextDouble();
                total += studentMarks[i][j];
                if (studentMarks[i][j] < 50) {
                    allMarksCorrect = false;
                }
            }

            averageMarks [i] = Math.round((double)total / SUBJECTS * 100.0) / 100.0;


            switch ((int) (averageMarks[i] / 10)) {
                case 10:
                case 9:
                    studentGrades [i] = 'A';
                    break;
                case 8:
                    studentGrades [i] = 'B';
                    break;
                case 7:
                    studentGrades [i] = 'C';
                    break;
                case 6:
                    studentGrades [i] = 'D';
                    break;
                case 5:
                    studentGrades [i] = 'E';
                    break;
                default:
                    studentGrades [i] = 'F';
            }

            if (allMarksCorrect && averageMarks [i] >= 50) {
                passedStudents++;
            } else {
                failedStudents++;
            }

            sumOfMarks += averageMarks [i];
            if (averageMarks [i] > highestMark) {
                topRow = i;
            }
            highestMark = Math.max(highestMark, averageMarks [i]);
        }

        System.out.println("\nSTUDENT PERFORMANCE REPORT");
        System.out.printf("%-8s%-14s%-10s%s%n", "ID", "Name", "Average", "Grade");
        for (int i = 0; i < n; i++) {
            System.out.printf("%-8d%-14s%-10.2f%c%n", studentIDS [i], studentNames[i], averageMarks [i], studentGrades[i]);
        }

        double classAverage = Math.round(sumOfMarks / n * 100.0) / 100.0;
        System.out.println();
        System.out.printf("Class Average: %.2f%n", classAverage);
        System.out.printf("Highest Average: %s (%.2f)%n", studentNames[topRow], highestMark);
        System.out.println("Passed Students: " + passedStudents);
        System.out.println("Failed Students: " + failedStudents);

        System.out.print("\nSearch Student ID: ");
        int searchId = sc.nextInt();
        boolean found = false;
        for (int i = 0; i < n; i++) {
            if (studentIDS [i] == searchId) {
                System.out.println("Student Found: " + studentNames[i]);
                System.out.println("Grade: " + studentGrades [i]);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Student not found.");
        }
        sc.close();
    }
}