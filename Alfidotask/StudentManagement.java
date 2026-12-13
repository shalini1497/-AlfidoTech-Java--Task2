
import java.util.Scanner;

public class StudentManagement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] names = new String[100];
        String[] ids = new String[100];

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
                        System.out.print("Enter Student ID: ");
                        ids[count] = sc.nextLine();

                        System.out.print("Enter Student Name: ");
                        names[count] = sc.nextLine();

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
                        System.out.println("\nStudent Details:");

                        for (int i = 0; i < count; i++) {
                            System.out.println("ID: " + ids[i]
                                    + " | Name: " + names[i]);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Student ID to search: ");
                    String searchId = sc.nextLine();

                    boolean found = false;

                    for (int i = 0; i < count; i++) {
                        if (ids[i].equals(searchId)) {
                            System.out.println("Student Found!");
                            System.out.println("ID: " + ids[i]);
                            System.out.println("Name: " + names[i]);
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



