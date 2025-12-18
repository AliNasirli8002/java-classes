package assignment6;

import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        StudentManager studentManager = new StudentManager();
        while(true){
            System.out.println("====== STUDENT MANAGER ======");
            System.out.println("1. Add student");
            System.out.println("2. Remove student");
            System.out.println("3. Update student");
            System.out.println("4. Deactivate student");
            System.out.println("5. Show all students");
            System.out.println("6. Search students");
            System.out.println("7. Clear all");
            System.out.println("8. Exit");
            System.out.println("Choose option:");

            int choice = Integer.parseInt(sc.nextLine());

            if (choice == 1){
                System.out.println("Enter name:");
                String name = sc.nextLine();
                System.out.println("Enter group:");
                String group = sc.nextLine();
                System.out.println("Enter score:");
                Double score = Double.parseDouble(sc.nextLine());
                studentManager.addStudent(name, group, score);
            }

            if (choice == 2){
                System.out.println("Enter task ID to remove:");
                Integer id = Integer.parseInt(sc.nextLine());
                studentManager.removeStudent(id);
            }

            if (choice == 3){
                System.out.println("Enter student ID to update:");
                Integer id = Integer.parseInt(sc.nextLine());
                System.out.println("Enter new name:");
                String newName = sc.nextLine();
                System.out.println("Enter new group:");
                String newGroup = sc.nextLine();
                System.out.println("Enter score:");
                Double newScore = Double.parseDouble(sc.nextLine());
                studentManager.updateStudent(id, newName, newGroup, newScore);
            }

            if (choice == 4){
                System.out.println("Enter student ID to deactivate:");
                Integer id = Integer.parseInt(sc.nextLine());
                studentManager.deactivateStudent(id);
            }
            
            if (choice == 5){
                studentManager.showAll();
            }

            if (choice == 6){
                System.out.println("Enter keyword to search:");
                String keyword = sc.nextLine();
                Student foundStudent = studentManager.search(keyword);
                if (foundStudent != null){
                    foundStudent.studentToString();
                }
            }

            if (choice == 7){
                studentManager.clearAll();
            }

            if (choice == 8){
                break;
            }
        }
    }
}