package model;

public class Task {
    private String title;
    private String description;
    private int priority;
    private boolean isCompleted;

    public Task(String title, String description, int priority) {
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.isCompleted = false;
    }

    public void setCompleted(boolean completed) {
        isCompleted = completed;
    }

    @Override
    public String toString() {
        return "[Title: " + title +
                ", Description: " + description +
                ", Priority: " + priority +
                ", Completed: " + (isCompleted ? "Yes" : "No") + "]";
    }
}
