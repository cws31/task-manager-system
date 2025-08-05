package view;

import model.Task;
import java.util.*;

public class TaskView {
    private Scanner scanner = new Scanner(System.in);

    public int showMenu() {
        System.out.println("\n--- Task Manager ---");
        System.out.println("1. Add Task");
        System.out.println("2. View Tasks");
        System.out.println("3. Mark Task Complete");
        System.out.println("4. Update Task");
        System.out.println("5. Exit");
        System.out.print("Choose: ");
        return scanner.nextInt();
    }

    public Task getTaskInput() {
        scanner.nextLine(); // consume newline
        System.out.print("Enter Title: ");
        String title = scanner.nextLine();
        System.out.print("Enter Description: ");
        String description = scanner.nextLine();
        System.out.print("Enter Priority (1-High, 2-Medium, 3-Low): ");
        int priority = scanner.nextInt();
        return new Task(title, description, priority);
    }

    public int getTaskIndex() {
        System.out.print("Enter Task Index: ");
        return scanner.nextInt();
    }

    public void showTasks(List<Task> tasks) {
        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
        } else {
            for (int i = 0; i < tasks.size(); i++) {
                System.out.println(i + ": " + tasks.get(i));
            }
        }
    }

    public void showMessage(String msg) {
        System.out.println(msg);
    }
}
