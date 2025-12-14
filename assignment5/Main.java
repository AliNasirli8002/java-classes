package assignment5;

import java.util.ArrayList;
import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        TaskManager taskManager = new TaskManager()
        while(true){
            System.out.println("====== TASK MANAGER ======");
            System.out.println("1. Add task");
            System.out.println("2. Remove task");
            System.out.println("3. Update task");
            System.out.println("4. Mark task as completed");
            System.out.println("5. Show all tasks");
            System.out.println("6. Search tasks");
            System.out.println("7. Clear all tasks");
            System.out.println("8. Exit");
            System.out.println("Choose option:");

            int choice = Integer.parseInt(sc.nextLine());\

            if (choice == 1){
                System.out.println("Enter title:");
                String title = sc.nextLine();
                System.out.println("Enter description:");
                String description = sc.nextLine();
                taskManager.addTask(title, description);
            }

            if (choice == 2){
                System.out.println("Enter task ID to remove:");
                Integer id = Integer.parseInt(sc.nextLine());
                taskManager.removeTask(id);
            }

            if (choice == 3){
                System.out.println("Enter task ID to update:");
                Integer id = Integer.parseInt(sc.nextLine());
                System.out.println("Enter new title:");
                String newTitle = sc.nextLine();
                System.out.println("Enter new description:");
                String newDescription = sc.nextLine();
                System.out.println("Is it completed? (true/false):");
                Boolean completed = Boolean.parseBoolean(sc.nextLine());
                taskManager.updateTask(id, newTitle, newDescription, completed);
            }

            if (choice == 4){
                System.out.println("Enter task ID to mark as completed:");
                Integer id = Integer.parseInt(sc.nextLine());
                taskManager.markAsCompleted(id);
            }
            
            if (choice == 5){
                taskManager.getAllTasks();
            }

            if (choice == 6){
                System.out.println("Enter keyword to search:");
                String keyword = sc.nextLine();
                Task foundTask = taskManager.search(keyword);
                if (foundTask != null){
                    foundTask.toString();
                }
            }

            if (choice == 7){
                taskManager.clearAll();
            }

            if (choice == 8){
                break;
            }
        }
    }
}