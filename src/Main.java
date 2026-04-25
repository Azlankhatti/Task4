import java.util.*;

public class Main {

    public static void main(String[] args) {

        HashMap<Integer, String> students = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students (HashMap)");
            System.out.println("3. View Sorted Students (TreeMap)");
            System.out.println("4. Search Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine(); // consume newline
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    students.put(id, name);
                    System.out.println("Student Added!");
                    break;

                case 2:
                    System.out.println("\n--- Student List (HashMap) ---");
                    for (Map.Entry<Integer, String> entry : students.entrySet()) {
                        System.out.println(entry.getKey() + " -> " + entry.getValue());
                    }
                    break;

                case 3:
                    System.out.println("\n--- Sorted Student List (TreeMap) ---");
                    TreeMap<Integer, String> sorted = new TreeMap<>(students);

                    sorted.forEach((k, v) -> System.out.println(k + " -> " + v));
                    break;

                case 4:
                    System.out.print("Enter ID to search: ");
                    int searchId = sc.nextInt();

                    if (students.containsKey(searchId)) {
                        System.out.println("Found: " + students.get(searchId));
                    } else {
                        System.out.println("Student Not Found!");
                    }
                    break;

                case 5:
                    System.out.print("Enter ID to delete: ");
                    int deleteId = sc.nextInt();

                    if (students.remove(deleteId) != null) {
                        System.out.println("Student Deleted!");
                    } else {
                        System.out.println("Student Not Found!");
                    }
                    break;

                case 6:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}