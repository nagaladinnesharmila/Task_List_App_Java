import java.util.Scanner;

public class TaskListApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TaskManager manager = new TaskManager();
        int choice = 0;

        System.out.println("✨ Welcome to Your Task List ✨");

        do {
            System.out.println("\n------ MENU ------");
            System.out.println("1️⃣  Add Task");
            System.out.println("2️⃣  View Tasks");
            System.out.println("3️⃣  Update Task");
            System.out.println("4️⃣  Mark Task Completed");
            System.out.println("5️⃣  Delete Task");
            System.out.println("6️⃣  Search Task");
            System.out.println("7️⃣  Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1:
                        System.out.print("Enter task title: ");
                        String title = sc.nextLine();
                        manager.addTask(title);
                        break;
                    case 2:
                        manager.viewTasks();
                        break;
                    case 3:
                        System.out.print("Enter task ID to update: ");
                        int uid = Integer.parseInt(sc.nextLine());
                        System.out.print("Enter new title: ");
                        String newTitle = sc.nextLine();
                        manager.updateTask(uid, newTitle);
                        break;
                    case 4:
                        System.out.print("Enter task ID to mark completed: ");
                        int cid = Integer.parseInt(sc.nextLine());
                        manager.markTaskCompleted(cid);
                        break;
                    case 5:
                        System.out.print("Enter task ID to delete: ");
                        int did = Integer.parseInt(sc.nextLine());
                        manager.deleteTask(did);
                        break;
                    case 6:
                        System.out.print("Enter keyword to search: ");
                        String keyword = sc.nextLine();
                        manager.searchTasks(keyword);
                        break;
                    case 7:
                        System.out.println("👋 Exiting... Have a productive day!");
                        break;
                    default:
                        System.out.println("❌ Invalid choice! Try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("⚠️ Please enter a valid number!");
            }

        } while (choice != 7);

        sc.close();
    }
}

