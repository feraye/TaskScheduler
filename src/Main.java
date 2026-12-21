import com.taskscheduler.model.Priority;
import com.taskscheduler.service.TaskScheduler;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TaskScheduler scheduler = new TaskScheduler();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Task Scheduler ===");
            System.out.println("1. Add task");
            System.out.println("2. Process next task");
            System.out.println("3. Undo last");
            System.out.println("4. View pending tasks");
            System.out.println("5. View completed tasks");
            System.out.println("6. View all tasks");
            System.out.println("0. Exit");
            System.out.print("Choice: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> {
                    System.out.print("Task name: ");
                    String name = scanner.nextLine().trim();
                    if (name.isEmpty()) {
                        System.out.println("Task name cannot be empty.");
                        break;
                    }
                    System.out.print("Priority (HIGH/MEDIUM/LOW): ");
                    String p = scanner.nextLine().trim().toUpperCase();
                    try {
                        Priority priority = Priority.valueOf(p);
                        scheduler.addTask(name, priority);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Invalid priority. Use HIGH, MEDIUM or LOW.");
                    }
                }
                case "2" -> scheduler.processNext();
                case "3" -> scheduler.undoLast();
                case "4" -> scheduler.printPending();
                case "5" -> scheduler.printCompleted();
                case "6" -> scheduler.printAll();
                case "0" -> {
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }
}