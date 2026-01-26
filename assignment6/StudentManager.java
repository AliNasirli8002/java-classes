package assignment6;

import java.util.ArrayList;

public class StudentManager {
    private ArrayList<Student> students = new ArrayList();
    private Integer nextId = 1;

    public void addStudent(String name, String group, Double score){
        Student student = new Student();
        student.setId(nextId++);
        student.setName(name);
        student.setGroup(group);
        student.setScore(score);
        student.setActive(true);
        students.add(student);
    }

    public void removeStudent(Integer id){
        Student student = findById(id);
        students.remove(student);
    }

    public void updateStudent(Integer id, String newName, String newGroup, Double newScore){
        Student student = findById(id);
        student.setName(newName);
        student.setGroup(newGroup);
        student.setScore(newScore);
    }

    public void deactivateStudent(Integer id){
        Student student = findById(id);
        student.deactivate();
    }

    public Student search(String keyword){
        if (keyword == null || keyword.isBlank()){
            System.out.println("INPUT PROPER KEYWORD");
            return null;
        }
        for (Student student : students){
            String n = student.getName();
            String g = student.getGroup();
            if ( n != null && n.toLowerCase().contains(keyword.toLowerCase()) || n != null && g.toLowerCase().contains(keyword.toLowerCase())){
                return student;
            }
        }
        System.out.println("NO TASK FOUND");
        return null;
    }

    public void showAll(){
        for (Student student : students){
            student.studentToString();
        }
    }

    public void clearAll(){
        students.clear();
    }

    private Student findById(Integer id){
        if (id == null){
            return null;
        }

        for (Student student : students){
            if (student.getId().equals(id)){
                return student;
            }
        }
        return null;
    }
}
