import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        StudentManager manager = new StudentManager();
        int choice = -1;

        do {
            System.out.println("\n=== Student Record Manager ===");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Search Student");
            System.out.println("4. Display All Students");
            System.out.println("5. Sort by GPA");
            System.out.println("6. Count Students Above GPA (Recursive)");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
                continue;
            }

            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Invalid ID.");
                        scanner.next();
                        break;
                    }
                    int id = scanner.nextInt();
                    scanner.nextLine();
                     System.out.print("Enter First Name: ");
                     String firstName = scanner.nextLine();
                     System.out.print("Enter Last Name: ");
                    String lastName = scanner.nextLine();
                    
                    

                    System.out.print("Enter GPA (0.0 - 4.0): ");
                    if (!scanner.hasNextDouble()) {
                        System.out.println("Invalid GPA.");
                        scanner.next();
                        break;
                    }
                    double gpa = scanner.nextDouble();

                    if (gpa < 0.0 || gpa > 4.0) {
                        System.out.println("GPA must be between 0.0 and 4.0.");
                        break;
                    }

                    Student newStudent = new Student(id, firstName, lastName, gpa);
                    if (manager.addStudent(newStudent)) {
                        System.out.println("Student added successfully.");
                    } else {
                        System.out.println("Error: Duplicate ID. Student not added.");
                    }
                    break;

                case 2:
                    System.out.print("Enter ID to remove: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Invalid ID.");
                        scanner.next();
                        break;
                    }
                    int removeId = scanner.nextInt();

                    if (manager.removeStudent(removeId)) {
                        System.out.println("Student removed.");
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter ID to search: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Invalid ID.");
                        scanner.next();
                        break;
                    }
                    int searchId = scanner.nextInt();

                    Student found = manager.searchById(searchId);
                    if (found != null) {
                        System.out.println(found);
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 4:
                    manager.displayAll();
                    break;

                case 5:
                    manager.sortByGpa();
                    System.out.println("Students sorted by GPA (highest to lowest).");
                    break;

                case 6:
                    System.out.print("Enter GPA threshold: ");
                    if (!scanner.hasNextDouble()) {
                        System.out.println("Invalid GPA.");
                        scanner.next();
                        break;
                    }
                    double threshold = scanner.nextDouble();
                    int count = manager.countAboveGpa(threshold);
                    System.out.println("Students above " + threshold + ": " + count);
                    break;

                case 0:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 0);

        scanner.close();
    }
}