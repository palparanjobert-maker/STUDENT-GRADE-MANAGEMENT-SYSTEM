import java.util.Scanner;

class Student {
    String idNumber;
    String name;
    double[] grades;
    double average;
    String remark;

    public Student(String idNumber, String name, double[] grades) {
        this.idNumber = idNumber;
        this.name = name;
        this.grades = grades;
        this.average = computeAverage();
        this.remark = getRemark();
    }

    private double computeAverage() {
        double sum = 0;
        for (double grade : grades) {
            sum += grade;
        }
        return sum / grades.length;
    }

    private String getRemark() {
        if (average >= 90) {
            return "Excellent";
        } else if (average >= 80) {
            return "Very Good";
        } else if (average >= 70) {
            return "Good";
        } else if (average >= 60) {
            return "Needs Improvement";
        } else {
            return "Fail";
        }
    }
}

public class StudentGradeManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Student[] students = new Student[100];
        int count = 0;

        while (true) {
            System.out.println("STUDENT GRADE MANAGEMENT SYSTEM");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    if (count < students.length) {
                        students[count] = getStudentInfo(scanner);
                        count++;
                    } else {
                        System.out.println("Student list is full.");
                    }
                    break;
                case 2:
                    if (count > 0) {
                        displayStudents(students, count);
                    } else {
                        System.out.println("No students added yet.");
                    }
                    break;
                case 3:
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static Student getStudentInfo(Scanner scanner) {
        System.out.print("Enter ID Number: ");
        String idNumber = scanner.nextLine();
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        double[] grades = new double[3];
        for (int i = 0; i < 3; i++) {
            while (true) {
                try {
                    System.out.print("Enter Grade for Subject " + (i + 1) + ": ");
                    double grade = scanner.nextDouble();
                    scanner.nextLine(); 
                    if (grade >= 0 && grade <= 100) {
                        grades[i] = grade;
                        break;
                    } else {
                        System.out.println("Grade must be between 0 and 100.");
                    }
                } catch (Exception e) {
                    System.out.println("Invalid input. Please enter a number.");
                    scanner.nextLine(); 
                }
            }
        }
        return new Student(idNumber, name, grades);
    }

    private static void displayStudents(Student[] students, int count) {
        System.out.println("-----------------------------------------------------");
        System.out.println("ID       Name              Average     Remark");
        System.out.println("-----------------------------------------------------");
        for (int i = 0; i < count; i++) {
            Student student = students[i];
            System.out.printf("%-8s %-15s %-10.2f %s%n", student.idNumber, student.name, student.average, student.remark);
        }
        System.out.println("-----------------------------------------------------");
    }
}