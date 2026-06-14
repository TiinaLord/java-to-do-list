/**
 * A class is a blueprint for creating objects.
 *
 * The Task class describes what every task in our to-do list should have:
 * an id number, a text description, and a completion status.
 *
 * Each time we create a new Task with "new Task(...)", Java creates a Task
 * object. That object stores the actual data for one task in the list.
 */
public class Task {
    private int id;
    private String description;
    private boolean completed;

    public Task(int id, String description) {
        this.id = id;
        this.description = description;
        this.completed = false;
    }

    public int getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markCompleted() {
        completed = true;
    }

    public void markNotCompleted() {
        completed = false;
    }
    @Override
    public String toString() {
        String status = completed ? "Completed" : "Not completed";
        return id + ". " + description + " [" + status + "]";
    }

}
