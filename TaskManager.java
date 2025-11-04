import java.io.*;
import java.util.*;

public class TaskManager {
    private List<Task> tasks;
    private final String FILE_NAME = "tasks.txt";

    public TaskManager() {
        tasks = new ArrayList<>();
        loadTasksFromFile();
    }

    public void addTask(String title) {
        int id = tasks.size() + 1;
        tasks.add(new Task(id, title));
        saveTasksToFile();
        System.out.println("✅ Task added successfully!");
    }

    public void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("😴 No tasks found!");
        } else {
            System.out.println("\n📋 Your Tasks:");
            tasks.forEach(System.out::println);
        }
    }

    public void updateTask(int id, String newTitle) {
        Task task = findTaskById(id);
        if (task != null) {
            task.setTitle(newTitle);
            saveTasksToFile();
            System.out.println("✏️ Task updated successfully!");
        } else {
            System.out.println("❌ Task not found!");
        }
    }

    public void markTaskCompleted(int id) {
        Task task = findTaskById(id);
        if (task != null) {
            task.markCompleted();
            saveTasksToFile();
            System.out.println("🎯 Task marked as completed!");
        } else {
            System.out.println("❌ Task not found!");
        }
    }

    public void deleteTask(int id) {
        Task task = findTaskById(id);
        if (task != null) {
            tasks.remove(task);
            saveTasksToFile();
            System.out.println("🗑️ Task deleted!");
        } else {
            System.out.println("❌ Task not found!");
        }
    }

    public void searchTasks(String keyword) {
        List<Task> found = new ArrayList<>();
        for (Task t : tasks) {
            if (t.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                found.add(t);
            }
        }
        if (found.isEmpty()) {
            System.out.println("🔍 No matching tasks found!");
        } else {
            System.out.println("🔎 Search Results:");
            found.forEach(System.out::println);
        }
    }

    private Task findTaskById(int id) {
        for (Task t : tasks) {
            if (t.getId() == id) return t;
        }
        return null;
    }

    private void saveTasksToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Task t : tasks) {
                writer.write(t.getId() + "," + t.getTitle() + "," + t.isCompleted());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("⚠️ Error saving tasks!");
        }
    }

    private void loadTasksFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                int id = Integer.parseInt(parts[0]);
                String title = parts[1];
                boolean completed = Boolean.parseBoolean(parts[2]);
                Task task = new Task(id, title);
                if (completed) task.markCompleted();
                tasks.add(task);
            }
        } catch (IOException e) {
            System.out.println("⚠️ Error loading tasks!");
        }
    }
}

