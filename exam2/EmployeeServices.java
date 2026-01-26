package exam2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Scanner;

public class EmployeeServices{
    private ArrayList<Employee> employees = new ArrayList<>();
    private HashMap<Integer, Employee> employeesHash = new HashMap<>();
    private Scanner scanner = new Scanner(System.in);
    
    public void addEmployee(){
            try {
                System.out.print("Enter ID: ");
                int id = Integer.parseInt(scanner.nextLine());
                
                if (employeesHash.containsKey(id)){
                    throw new invalidIdException("Error: employee already exists.");
                }

                System.out.print("Enter name: ");
                String name = scanner.nextLine();
                System.out.print("Enter department: ");
                String dept = scanner.nextLine();
                System.out.print("Enter salary: ");
                double salary = Double.parseDouble(scanner.nextLine());

                Employee newEmployee = new Employee(id, name, dept, salary);
                employees.add(newEmployee);
                employeesHash.put(id, newEmployee);
                System.out.println("Employee added.");
            }

            catch (invalidIdException e){
                System.out.println(e.getMessage());
            }
    }

    public void removeEmployee(){
        try {
            System.out.print("Enter ID to remove: ");
            int id = Integer.parseInt(scanner.nextLine());

            if (!employeesHash.containsKey(id)){
                throw new invalidIdException("Error: employee does not exist.");
            }

            Employee employee = employeesHash.get(id);
            employees.remove(employee);
            employeesHash.remove(id);
            System.out.println("Employee removed.");

        } 
        
        catch (invalidIdException e){
            System.out.println(e.getMessage());
        }
    }

    public void showAllEmployees(){
        employees.stream().forEach(n -> n.employeeToString());
    }

    public void sortByName(){
        Collections.sort(employees, (a, b) -> a.getName().compareTo(b.getName()));
    }

    public void sortBySalary(){
        Collections.sort(employees, (a, b) -> Double.compare(a.getSalary(), b.getSalary()));
    }

    public void sortByDepartmentThenName(){
        employees.stream().sorted(Comparator.comparing((Employee n) -> n.getDepartment()).thenComparing(n -> n.getName())).forEach(n -> n.employeeToString());
    }

    public void sortEmployees() {
        System.out.println("1. Sort by Name\n2. Sort by Salary\n3. Sort by Dept then Name");
        System.out.print("Choice: ");
        String choice = scanner.nextLine();
        
        switch (choice) {
            case "1" -> sortByName();
            case "2" -> sortBySalary();
            case "3" -> sortByDepartmentThenName();
            default -> System.out.println("Invalid choice.");
        }
    }

    public void searchEmployeeByName(String str){
        employees.stream().filter(n -> n.getName().contains(str)).forEach(n -> n.employeeToString());
    }

    public void searchEmployeeById(Integer id){
        employees.stream().filter(n -> n.getId().equals(id)).forEach(n -> n.employeeToString());
    }

    public void searchEmployee() {
        System.out.println("1. Search by ID\n2. Search by Name");
        String choice = scanner.nextLine();
        
        if (choice.equals("1")) {
            System.out.print("Enter ID: ");
            int id = Integer.parseInt(scanner.nextLine());
            searchEmployeeById(id);
        } else {
            System.out.print("Enter Name: ");
            String name = scanner.nextLine();
            searchEmployeeByName(name);
        }
    }

    public void calculateAnalytics(){
        Double avg = employees.stream().mapToDouble(e -> e.getSalary()).average().orElse(0.0);
        Double max = employees.stream().mapToDouble(e -> e.getSalary()).max().orElse(0.0);
        System.out.println("Average: " + avg);
        System.out.println("Highest: " + max);
        System.out.println("Top 3: ");
        employees.stream().map(n -> n.getSalary()).sorted((a, b) -> a.compareTo(b)).limit(3).forEach(n -> System.out.print(n + " "));
    }
}
