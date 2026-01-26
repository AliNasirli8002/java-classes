package exam2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

public class EmployeeServices {
    private ArrayList<Employee> employees = new ArrayList<>();
    private HashMap<Integer, Employee> employeesHash = new HashMap<>();
    
    public void addEmployee(Employee employee){
        if (employee != null){    
            employees.add(employee);
            employeesHash.put(employee.getId(), employee);
        }
    }

    public void removeEmployee(Integer id){
        if (id != null){
            if (employeesHash.containsKey(id) == true){
                employees.remove(employeesHash.get(id));
                employeesHash.remove(id);
            }
        }
    }

    public void showAllStudents(){
        employees.stream().forEach(n -> n.employeeToString());
    }

    public void sortByName(){
        Collections.sort(employees, (a, b) -> a.getName().compareTo(b.getName()));
    }

    public void sortBySalary(){
        Collections.sort(employees, (a, b) -> Double.compare(a.getSalary(), b.getSalary()));
    }

    public void sortByDepartmentThenName() {
        Comparator<Employee> comp = (a, b) -> a.getDepartment().compareTo(b.getDepartment());
        employees.sort(comp.thenComparing((a, b) -> a.getName().compareTo(b.getName())));
    } 

    public Employee searchEmployeeById(Integer id) {
        return employees.stream().filter(n -> n.getId().equals(id)).findFirst().orElse(null);
    }

    public Employee searchEmployeeByName(String str){
        return employees.stream().filter(n -> n.getName().contains(str)).findFirst().orElse(null);
    }
}
