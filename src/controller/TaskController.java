package controller;

import model.*;
import view.*;

public class TaskController {
    private TaskManager model;
    private TaskView view;

    public TaskController(TaskManager model, TaskView view) {
        this.model = model;
        this.view = view;
    }

    public void run() {
        boolean exit = false;
        while (!exit) {
            int choice = view.showMenu();
            switch (choice) {
                case 1 -> {
                    Task task = view.getTaskInput();
                    model.addTask(task);
                    view.showMessage("Task added!");
                }
                case 2 -> view.showTasks(model.getAllTasks());
                case 3 -> {
                    int index = view.getTaskIndex();
                    model.markTaskAsComplete(index);
                    view.showMessage("Task marked complete.");
                }
                case 4 -> {
                    int index = view.getTaskIndex();
                    Task updated = view.getTaskInput();
                    model.updateTask(index, updated);
                    view.showMessage("Task updated.");
                }
                case 5 -> {
                    exit = true;
                    view.showMessage("Exiting...");
                }
                default -> view.showMessage("Invalid choice.");
            }
        }
    }
}
