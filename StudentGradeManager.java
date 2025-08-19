import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    ArrayList<Integer> grades;

    Student(String name) {
        this.name = name;
        this.grades = new ArrayList<>();
    }

    void addGrade(int grade) {
        grades.add(grade);
    }

    double getAverage() {
        int sum = 0;
        for (int g : grades) {
            sum += g;
        }
        return grades.size() > 0 ? (double) sum / grades.size() : 0;
    }

    int getHighest() {
        int max = Integer.MIN_VALUE;
        for (int g : grades) {
            if (g > max) max = g;
        }
        return grades.size() > 0 ? max : 0;
    }

    int getLowest() {
        int min = Integer.MAX_VALUE;
        for (int g : grades) {
            if (g < min) min = g;
        }
        return grades.size() > 0 ? min : 0;
    }

    void displayReport() {
        System.out.println("\n--- Report for " + name + " ---");
        System.out.println("Grades: " + grades);
        System.out.println("Average: " + getAverage());
        System.out.println("Highest: " + getHighest());
        System.out.println("Lowest: " + getLowest());
    }
}

public class StudentGradeManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        while (true) {
            System.out.println("\n===== Student Grade Manager =====");
            System.out.println("1. Add Student");
            System.out.println("2. Add Grade to Student");
            System.out.println("3. Display Student Report");
            System.out.println("4. Display All Students Summary");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();
                    students.add(new Student(name));
                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No students available. Add a student first.");
                        break;
                    }
                    System.out.print("Enter student name: ");
                    String stuName = sc.nextLine();
                    Student found = null;
                    for (Student s : students) {
                        if (s.name.equalsIgnoreCase(stuName)) {
                            found = s;
                            break;
                        }
                    }
                    if (found == null) {
                        System.out.println("Student not found!");
                    } else {
                        System.out.print("Enter grade (0-100): ");
                        int grade = sc.nextInt();
                        found.addGrade(grade);
                        System.out.println("Grade added!");
                    }
                    break;

                case 3:
                    if (students.isEmpty()) {
                        System.out.println("No students available.");
                        break;
                    }
                    System.out.print("Enter student name: ");
                    String reportName = sc.nextLine();
                    Student stu = null;
                    for (Student s : students) {
                        if (s.name.equalsIgnoreCase(reportName)) {
                            stu = s;
                            break;
                        }
                    }
                    if (stu == null) {
                        System.out.println("Student not found!");
                    } else {
                        stu.displayReport();
                    }
                    break;

                case 4:
                    if (students.isEmpty()) {
                        System.out.println("No students available.");
                        break;
                    }
                    System.out.println("\n===== All Students Summary =====");
                    for (Student s : students) {
                        System.out.println("Student: " + s.name);
                        System.out.println("Average: " + s.getAverage() +
                                           " | Highest: " + s.getHighest() +
                                           " | Lowest: " + s.getLowest());
                        System.out.println("--------------------------------");
                    }
                    break;

                case 5:
                    System.out.println("Exiting... Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}

