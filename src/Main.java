import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        System.out.println("=============================================");
        System.out.println("   WELCOME TO STUDENT MANAGEMENT SYSTEM");
        System.out.println("=============================================");

        while (true) {
            System.out.println("\n========== STUDENT MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add Student");
            System.out.println("2. Update Student");
            System.out.println("3. View Students");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Choose an option : ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addStudent(students, sc);
                    break;
                case 2:
                    updateStudent(students, sc);
                    break;
                case 3:
                    viewStudent(students);
                    break;
                case 4:
                    deleteStudent(students, sc);
                    break;
                case 5:
                    System.out.println("Thank you... Exiting!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Please enter a correct option number.");
            }
        }
    }

    // ========== FIND STUDENT ==========
    private static Student findStudent(ArrayList<Student> students, int id) {
        for (Student student : students) {
            if (student.getRegNo() == id) {
                return student;
            }
        }
        return null;
    }

    // ========== ADD STUDENT ==========
    private static void addStudent(ArrayList<Student> students, Scanner sc) {
        try {
            System.out.print("Enter the Student ID : ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter the name : ");
            String name = sc.nextLine();

            System.out.print("Enter the age : ");
            int age = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter the GPA : ");
            double gpa = sc.nextDouble();
            sc.nextLine();

            Student student = new Student(id, name, age, gpa);
            students.add(student);
            System.out.println("Student added successfully...");
            student.displayInformation();
        } catch (Exception e) {
            System.out.println("Error : " + e);
            sc.nextLine();
        }
    }

    // ========== UPDATE STUDENT ==========
    private static void updateStudent(ArrayList<Student> students, Scanner sc) {
        try {
            System.out.print("Enter the student ID : ");
            int id = sc.nextInt();
            sc.nextLine();

            Student student = findStudent(students, id);
            if (student == null) {
                System.out.println("No student with that id");
            } else {
                System.out.println("\n1. Change the student name");
                System.out.println("2. Change the age");
                System.out.println("3. Change the GPA");
                System.out.print("Select an option : ");
                int option = sc.nextInt();
                sc.nextLine();

                switch (option) {
                    case 1:
                        System.out.print("Enter the new name : ");
                        student.setName(sc.nextLine());
                        System.out.println("Student Updated Successfully.");
                        break;
                    case 2:
                        System.out.print("Enter the new age : ");
                        int newAge = sc.nextInt();
                        sc.nextLine();
                        student.setAge(newAge);
                        System.out.println("Student Updated Successfully.");
                        break;
                    case 3:
                        System.out.print("Enter the new GPA : ");
                        double newGpa = sc.nextDouble();
                        sc.nextLine();
                        student.setGpa(newGpa);
                        System.out.println("Student Updated Successfully.");
                        break;
                    default:
                        System.out.println("Invalid option");
                }
            }
        } catch (Exception e) {
            System.out.println("Error : " + e);
            sc.nextLine();
        }
    }

    // ========== VIEW STUDENTS ==========
    private static void viewStudent(ArrayList<Student> students) {
        if (students.isEmpty()) {
            System.out.println("No students in the system.");
        } else {
            System.out.println("\n========== ALL STUDENTS ==========");
            for (Student student : students) {
                student.displayInformation();
                System.out.println();
            }
        }
    }

    // ========== DELETE STUDENT ==========
    private static void deleteStudent(ArrayList<Student> students, Scanner sc) {
        try {
            System.out.print("Enter the student ID : ");
            int id = sc.nextInt();
            sc.nextLine();

            Student student = findStudent(students, id);
            if (student == null) {
                System.out.println("No student with that id");
            } else {
                students.remove(student);
                System.out.println("Student deleted successfully");
            }
        } catch (Exception e) {
            System.out.println("Error : " + e);
        }
    }
}