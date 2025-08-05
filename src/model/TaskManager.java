package model;

import java.util.*;

public class TaskManager {
    private List<Task> taskList = new ArrayList<>();

    public void addTask(Task task) {
        taskList.add(task);
    }

    public List<Task> getAllTasks() {
        return taskList;
    }

    public void markTaskAsComplete(int index) {
        if (index >= 0 && index < taskList.size()) {
            taskList.get(index).setCompleted(true);
        }
    }

    public void updateTask(int index, Task task) {
        if (index >= 0 && index < taskList.size()) {
            taskList.set(index, task);
        }
    }
}
