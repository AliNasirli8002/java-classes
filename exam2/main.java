package exam2;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        EmployeeServices service = new EmployeeServices();

        while (true) {
            System.out.println("\n--- Employee Management System ---");
            System.out.println("1. Add employee");
            System.out.println("2. Remove employee");
            System.out.println("3. Show all employees");
            System.out.println("4. Sort employees");
            System.out.println("5. Search employee");
            System.out.println("6. Salary analytics");
            System.out.println("7. Exit");
            System.out.print("Choose option: ");
            
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> service.addEmployee(); 
                case 2 -> service.removeEmployee();
                case 3 -> service.showAllEmployees();
                case 4 -> service.sortEmployees();
                case 5 -> service.searchEmployee();
                case 6 -> service.calculateAnalytics();
                case 7 -> {
                    System.out.println("Exiting");
                    return;
                }
                default -> System.out.println("Invalid option");
            }
        }
    }
}