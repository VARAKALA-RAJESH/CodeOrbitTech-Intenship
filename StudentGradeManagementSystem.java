import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    double marks;

    Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }
}

public class StudentGradeManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.println("========================================");
        System.out.println("    STUDENT GRADE MANAGEMENT SYSTEM");
        System.out.println("========================================");

        int numberOfStudents;

        while (true) {
            try {
                System.out.print("Enter number of students: ");
                numberOfStudents = Integer.parseInt(sc.nextLine());

                if (numberOfStudents <= 0) {
                    System.out.println("Number of students must be greater than 0.");
                    continue;
                }
                break;

            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter a valid integer.");
            }
        }

        // Input Student Details
        for (int i = 1; i <= numberOfStudents; i++) {

            System.out.println("\nStudent " + i);

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            double marks;

            while (true) {
                try {
                    System.out.print("Enter Marks (0-100): ");
                    marks = Double.parseDouble(sc.nextLine());

                    if (marks < 0 || marks > 100) {
                        System.out.println("Marks should be between 0 and 100.");
                    } else {
                        break;
                    }

                } catch (NumberFormatException e) {
                    System.out.println("Invalid marks! Please enter numeric value.");
                }
            }

            students.add(new Student(name, marks));
        }

        // Calculations
        double total = 0;
        double highest = students.get(0).marks;
        double lowest = students.get(0).marks;

        String topper = students.get(0).name;
        String lowestStudent = students.get(0).name;

        for (Student s : students) {

            total += s.marks;

            if (s.marks > highest) {
                highest = s.marks;
                topper = s.name;
            }

            if (s.marks < lowest) {
                lowest = s.marks;
                lowestStudent = s.name;
            }
        }

        double average = total / students.size();

        // Report
        System.out.println("\n========================================");
        System.out.println("           STUDENT REPORT");
        System.out.println("========================================");

        System.out.printf("%-20s %-10s %-10s\n", "Student Name", "Marks", "Grade");

        System.out.println("----------------------------------------");

        for (Student s : students) {

            String grade;

            if (s.marks >= 90)
                grade = "A+";
            else if (s.marks >= 80)
                grade = "A";
            else if (s.marks >= 70)
                grade = "B";
            else if (s.marks >= 60)
                grade = "C";
            else if (s.marks >= 50)
                grade = "D";
            else
                grade = "F";

            System.out.printf("%-20s %-10.2f %-10s\n", s.name, s.marks, grade);
        }

        System.out.println("----------------------------------------");

        System.out.printf("Average Marks : %.2f\n", average);

        System.out.printf("Highest Marks : %.2f (%s)\n", highest, topper);

        System.out.printf("Lowest Marks  : %.2f (%s)\n", lowest, lowestStudent);

        System.out.println("========================================");

        sc.close();
    }
}