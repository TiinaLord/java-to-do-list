import java.util.ArrayList;
import java.util.Scanner;

public class ToDoList {
    public static void main(String[] args) {
        /*
         * An ArrayList is a resizable list from Java's standard library.
         *
         * We use ArrayList<Task> instead of a regular array because the number
         * of tasks can change while the program is running. A normal array has
         * a fixed size, but an ArrayList can grow when we add tasks and shrink
         * when we remove tasks.
         *
         * The "<Task>" part means this ArrayList stores only Task objects.
         */
        ArrayList<Task> tasks = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        boolean running = true;

        while (running) {
            showMenu();
            int choice = readInt(scanner, "Choose an option: ");

            switch (choice) {
                case 1:
                    addTask(tasks, scanner);
                    break;
                case 2:
                    showTasks(tasks);
                    break;
                case 3:
                    deleteTask(tasks, scanner);
                    break;
                case 4:
                    markTaskCompleted(tasks, scanner);
                    break;
                case 5:
                    markTaskNotCompleted(tasks, scanner);
                    break;
                case 6:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid menu option. Please choose a number from 1 to 6.");
            }

            System.out.println();
        }

        scanner.close();
    }

    private static void showMenu() {
        System.out.println("=== To-Do List ===");
        System.out.println("1. Add task");
        System.out.println("2. Show all tasks");
        System.out.println("3. Delete task by number");
        System.out.println("4. Mark task as completed");
        System.out.println("5. Mark task as not completed");
        System.out.println("6. Exit");
    }

    private static void addTask(ArrayList<Task> tasks, Scanner scanner) {
        System.out.print("Enter task description: ");
        String description = scanner.nextLine().trim();

        if (description.isEmpty()) {
            System.out.println("Task description cannot be empty.");
            return;
        }

        int id = getNextTaskId(tasks);

        /*
         * Here we create a Task object from the Task class.
         *
         * The Task class is the blueprint, and this new Task is one real object
         * with its own id, description, and completed value.
         */
        Task task = new Task(id, description);

        /*
         * tasks.add(task) adds the new Task object to the end of the ArrayList.
         * The ArrayList automatically makes room for the new element.
         */
        tasks.add(task);

        System.out.println("Task added successfully.");
    }

    private static void showTasks(ArrayList<Task> tasks) {
        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }

        System.out.println("Your tasks:");

        /*
         * A for-each loop goes through every element in a collection.
         *
         * For each Task object stored in the tasks ArrayList, Java temporarily
         * places that object into the variable named "task", then runs the code
         * inside the loop body.
         */
        for (Task task : tasks) {
            System.out.println(task);
        }
    }

    private static void deleteTask(ArrayList<Task> tasks, Scanner scanner) {
        if (tasks.isEmpty()) {
            System.out.println("No tasks to delete.");
            return;
        }

        showTasks(tasks);
        int taskId = readInt(scanner, "Enter task number to delete: ");
        int taskIndex = findTaskIndexById(tasks, taskId);

        if (taskIndex == -1) {
            System.out.println("Error: Task number " + taskId + " does not exist.");
            return;
        }

        /*
         * tasks.remove(index) removes the element at the given index.
         *
         * Important: an ArrayList index starts at 0, so the first element is at
         * index 0, the second element is at index 1, and so on.
         */
        Task removedTask = tasks.remove(taskIndex);

        System.out.println("Deleted task: " + removedTask.getDescription());
    }

    private static void markTaskCompleted(ArrayList<Task> tasks, Scanner scanner) {
        if (tasks.isEmpty()) {
            System.out.println("No tasks to mark as completed.");
            return;
        }

        showTasks(tasks);
        int taskId = readInt(scanner, "Enter task number to mark as completed: ");
        int taskIndex = findTaskIndexById(tasks, taskId);

        if (taskIndex == -1) {
            System.out.println("Error: Task number " + taskId + " does not exist.");
            return;
        }

        /*
         * tasks.get(index) returns the element stored at the given index.
         *
         * We use it here to get the Task object from the ArrayList so we can
         * change that object's completed status.
         */
        Task task = tasks.get(taskIndex);
        task.markCompleted();

        System.out.println("Task marked as completed.");
    }

    private static void markTaskNotCompleted(ArrayList<Task> tasks, Scanner scanner) {
        if (tasks.isEmpty()) {
            System.out.println("No tasks to mark as not completed.");
            return;
        }

        showTasks(tasks);
        int taskId = readInt(scanner, "Enter task number to mark as not completed: ");
        int taskIndex = findTaskIndexById(tasks, taskId);

        if (taskIndex == -1) {
            System.out.println("Error: Task number " + taskId + " does not exist.");
            return;
        }

        Task task = tasks.get(taskIndex);
        task.markNotCompleted();

        System.out.println("Task marked as not completed.");
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    private static int getNextTaskId(ArrayList<Task> tasks) {
        int highestId = 0;

        for (Task task : tasks) {
            if (task.getId() > highestId) {
                highestId = task.getId();
            }
        }

        return highestId + 1;
    }

    private static int findTaskIndexById(ArrayList<Task> tasks, int taskId) {
        for (int i = 0; i < tasks.size(); i++) {
            Task task = tasks.get(i);

            if (task.getId() == taskId) {
                return i;
            }
        }

        return -1;
    }
}
