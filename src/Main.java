import java.util.ArrayList;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentManager manager = new StudentManager();

    public static void main(String[] args) {
        int choice;

        do {
            printHeader("STUDENT MANAGEMENT SYSTEM");
            System.out.println("1. Add student");
            System.out.println("2. Edit student");
            System.out.println("3. Delete student");
            System.out.println("4. Search student");
            System.out.println("5. Sort students");
            System.out.println("6. Display all students");
            System.out.println("7. Show top student(s)");
            System.out.println("8. Show rank statistics");
            System.out.println("0. Exit");

            choice = getInt("Choose an option: ");

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> editStudent();
                case 3 -> deleteStudent();
                case 4 -> searchStudent();
                case 5 -> sortStudents();
                case 6 -> displayStudents(manager.getStudents(), "ALL STUDENTS");
                case 7 -> showTopStudents();
                case 8 -> showRankStatistics();
                case 0 -> System.out.println("Program closed.");
                default -> System.out.println("Invalid choice. Please try again.");
            }

            if (choice != 0) {
                pressEnterToContinue();
            }
        } while (choice != 0);
    }

    private static void addStudent() {
        printHeader("ADD STUDENT");

        String id;
        while (true) {
            System.out.print("Enter student ID: ");
            id = scanner.nextLine().trim();

            if (id.isEmpty()) {
                System.out.println("Student ID cannot be empty.");
            } else if (manager.isDuplicateId(id)) {
                System.out.println("Student ID already exists.");
            } else {
                break;
            }
        }

        String name = getValidName();
        double marks = getValidMarks();

        boolean added = manager.addStudent(new Student(id, name, marks));
        if (added) {
            System.out.println("Student added successfully.");
        } else {
            System.out.println("Failed to add student.");
        }
    }

    private static void editStudent() {
        printHeader("EDIT STUDENT");

        if (manager.isEmpty()) {
            System.out.println("Student list is empty.");
            return;
        }

        System.out.print("Enter student ID to edit: ");
        String id = scanner.nextLine().trim();

        Student student = manager.findById(id);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("Current information:");
        displaySingleStudent(student);

        String newName = getValidName();
        double newMarks = getValidMarks();

        boolean updated = manager.editStudent(id, newName, newMarks);
        if (updated) {
            System.out.println("Student updated successfully.");
        } else {
            System.out.println("Failed to update student.");
        }
    }

    private static void deleteStudent() {
        printHeader("DELETE STUDENT");

        if (manager.isEmpty()) {
            System.out.println("Student list is empty.");
            return;
        }

        System.out.print("Enter student ID to delete: ");
        String id = scanner.nextLine().trim();

        boolean deleted = manager.deleteStudent(id);
        if (deleted) {
            System.out.println("Student deleted successfully.");
        } else {
            System.out.println("Student not found.");
        }
    }

    private static void searchStudent() {
        printHeader("SEARCH STUDENT");

        if (manager.isEmpty()) {
            System.out.println("Student list is empty.");
            return;
        }

        System.out.println("1. Search by ID");
        System.out.println("2. Search by name");
        int choice = getInt("Choose search option: ");

        switch (choice) {
            case 1 -> {
                System.out.print("Enter student ID: ");
                String id = scanner.nextLine().trim();
                Student student = manager.findById(id);

                if (student == null) {
                    System.out.println("Student not found.");
                } else {
                    displaySingleStudent(student);
                }
            }
            case 2 -> {
                System.out.print("Enter student name keyword: ");
                String keyword = scanner.nextLine().trim();
                ArrayList<Student> result = manager.findByName(keyword);

                if (result.isEmpty()) {
                    System.out.println("No matching students found.");
                } else {
                    displayStudents(result, "SEARCH RESULT");
                }
            }
            default -> System.out.println("Invalid search option.");
        }
    }

    private static void sortStudents() {
        printHeader("SORT STUDENTS");

        if (manager.isEmpty()) {
            System.out.println("Student list is empty.");
            return;
        }

        System.out.println("1. Bubble Sort by marks (ascending)");
        System.out.println("2. Bubble Sort by marks (descending)");
        System.out.println("3. Quick Sort by marks (ascending)");
        System.out.println("4. Quick Sort by marks (descending)");
        System.out.println("5. Sort by name (A-Z)");

        int choice = getInt("Choose sort option: ");

        switch (choice) {
            case 1 -> {
                manager.bubbleSortByMarks(true);
                System.out.println("Sorted by Bubble Sort (marks ascending).");
            }
            case 2 -> {
                manager.bubbleSortByMarks(false);
                System.out.println("Sorted by Bubble Sort (marks descending).");
            }
            case 3 -> {
                manager.quickSortByMarks(true);
                System.out.println("Sorted by Quick Sort (marks ascending).");
            }
            case 4 -> {
                manager.quickSortByMarks(false);
                System.out.println("Sorted by Quick Sort (marks descending).");
            }
            case 5 -> {
                manager.sortByNameAscending();
                System.out.println("Sorted by name (A-Z).");
            }
            default -> System.out.println("Invalid sort option.");
        }
    }

    private static void showTopStudents() {
        printHeader("TOP STUDENT(S)");

        if (manager.isEmpty()) {
            System.out.println("Student list is empty.");
            return;
        }

        ArrayList<Student> topStudents = manager.getTopStudents();
        displayStudents(topStudents, "TOP STUDENT(S)");
    }

    private static void showRankStatistics() {
        printHeader("RANK STATISTICS");

        if (manager.isEmpty()) {
            System.out.println("Student list is empty.");
            return;
        }

        Map<String, Integer> stats = manager.getRankStatistics();

        System.out.printf("%-15s | %-10s%n", "Rank", "Quantity");
        System.out.println("-----------------|-----------");
        System.out.printf("%-15s | %-10d%n", "Fail", stats.get("Fail"));
        System.out.printf("%-15s | %-10d%n", "Medium", stats.get("Medium"));
        System.out.printf("%-15s | %-10d%n", "Good", stats.get("Good"));
        System.out.printf("%-15s | %-10d%n", "Very Good", stats.get("Very Good"));
        System.out.printf("%-15s | %-10d%n", "Excellent", stats.get("Excellent"));
    }

    private static void displayStudents(ArrayList<Student> list, String title) {
        printHeader(title);

        if (list.isEmpty()) {
            System.out.println("No data available.");
            return;
        }

        System.out.printf("%-10s | %-25s | %-8s | %-12s%n", "ID", "Name", "Marks", "Ranking");
        System.out.println("-----------|---------------------------|----------|--------------");

        for (Student student : list) {
            System.out.printf(
                    "%-10s | %-25s | %-8.2f | %-12s%n",
                    student.getId(),
                    student.getName(),
                    student.getMarks(),
                    student.getRanking()
            );
        }
    }

    private static void displaySingleStudent(Student student) {
        ArrayList<Student> oneStudent = new ArrayList<>();
        oneStudent.add(student);
        displayStudents(oneStudent, "STUDENT INFORMATION");
    }

    private static String getValidName() {
        while (true) {
            System.out.print("Enter student name: ");
            String name = scanner.nextLine().trim();

            if (name.isEmpty()) {
                System.out.println("Student name cannot be empty.");
            } else {
                return name;
            }
        }
    }

    private static double getValidMarks() {
        while (true) {
            System.out.print("Enter marks (0 - 10): ");
            String input = scanner.nextLine().trim();

            try {
                double marks = Double.parseDouble(input);
                if (marks < 0 || marks > 10) {
                    System.out.println("Marks must be between 0 and 10.");
                } else {
                    return marks;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a numeric value.");
            }
        }
    }

    private static int getInt(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter an integer.");
            }
        }
    }

    private static void printHeader(String title) {
        System.out.println();
        System.out.println("====================================================");
        System.out.println(title);
        System.out.println("====================================================");
    }

    private static void pressEnterToContinue() {
        System.out.println();
        System.out.print("Press Enter to continue...");
        scanner.nextLine();
    }
}