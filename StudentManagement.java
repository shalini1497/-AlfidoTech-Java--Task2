
import java.util.Scanner;

public class StudentManagement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] rollNo = new int[100];
        String[] names = new String[100];
        String[] departments = new String[100];
        double[] marks = new double[100];

        int count = 0;
        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    if (count < 100) {
                        System.out.print("Enter Roll Number: ");
                        rollNo[count] = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Student Name: ");
                        names[count] = sc.nextLine();

                        System.out.print("Enter Department: ");
                        departments[count] = sc.nextLine();

                        System.out.print("Enter Mark: ");
                        marks[count] = Double.parseDouble(sc.nextLine());

                        count++;

                        System.out.println("Student added successfully!");
                    } else {
                        System.out.println("Student list is full!");
                    }
                    break;

                case 2:
                    if (count == 0) {
                        System.out.println("No students found!");
                    } else {
                        System.out.println("\n----- Student Details -----");

                        for (int i = 0; i < count; i++) {
                            System.out.println("Roll Number: " + rollNo[i]);
                            System.out.println("Name: " + names[i]);
                            System.out.println("Department: " + departments[i]);
                            System.out.println("Mark: " + marks[i]);
                            System.out.println("---------------------------");
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Roll Number to Search: ");
                    int searchRoll = Integer.parseInt(sc.nextLine());

                    boolean found = false;

                    for (int i = 0; i < count; i++) {
                        if (rollNo[i] == searchRoll) {
                            System.out.println("\nStudent Found!");
                            System.out.println("Roll Number: " + rollNo[i]);
                            System.out.println("Name: " + names[i]);
                            System.out.println("Department: " + departments[i]);
                            System.out.println("Mark: " + marks[i]);
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student not found!");
                    }
                    break;

                case 4:
                    System.out.println("Thank you! Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 4);

        sc.close();
    }
}




