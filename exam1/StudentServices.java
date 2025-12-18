package exam1;

import java.util.ArrayList;

public class StudentServices {
    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student){
        if (student != null){    
            students.add(student);
        }
    }

    public Student findStudentById(Integer id){
        if (id == null){
            return null;
        }
        for (Student student : students){
            if (student.getId() == id){
                return student;
            }
            return null;
        }
        return null;
    }

    public Student findTopStudent(){
        var max = 0.0;
        Student topStudent = null;
        for (Student student : students){
            if (student.isPassing()){
                if (student.calculateAverageScore() > max){
                    max = student.calculateAverageScore();
                    topStudent = student;
                }
            }
        }
        return topStudent;
    }

    public void printStudentsWithStatus(){
        for (Student student : students){
            if (student.isPassing()){
                System.out.println(student.getName() + " - PASS");
            }
            System.out.println(student.getName() + " - FAIL");
        }
    }

    public void showAllStudents(){
        for (Student student : students){
            student.studentToString();
        }
    }
}
