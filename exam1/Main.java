package exam1;

import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        StudentServices studentServices = new StudentServices();
        while(true){
            System.out.println("1. Add student");
            System.out.println("2. Add exam to student");
            System.out.println("3. Show all students");
            System.out.println("4. Show pass/fail status");
            System.out.println("5. Show top student");
            System.out.println("6. Exit");
            System.out.println("Choose option:");

            int choice = Integer.parseInt(sc.nextLine());

            if (choice == 1){
                System.out.println("Enter ID:");
                Integer id = Integer.parseInt(sc.nextLine());
                System.out.println("Enter name:");
                String name = sc.nextLine();
                Student student = new Student(id, name);
                studentServices.addStudent(student);
            }

            if (choice == 2){
                System.out.println("Enter student ID to add exam:");
                Integer id = Integer.parseInt(sc.nextLine());
                System.out.println("Enter exam subject:");
                String subject = sc.nextLine();
                System.out.println("Enter score:");
                Double score = Double.parseDouble(sc.nextLine());
                Exam exam = new Exam(subject, score);
                studentServices.findStudentById(id).addExam(exam);
            }

            if (choice == 3){
                studentServices.showAllStudents();
            }

            if (choice == 4){
                studentServices.printStudentsWithStatus();
            }
            
            if (choice == 5){
                studentServices.findTopStudent();
            }

            if (choice == 6){
                break;
            }
        }
    }
}