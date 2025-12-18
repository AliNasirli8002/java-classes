package exam1;

import java.util.ArrayList;

public class Student {
    private Integer id;
    private String name;
    private ArrayList<Exam> exams = new ArrayList<>();

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public Integer getId(){
        return id;
    }

    public void setId(Integer id){
        this.id = id;
    }

    public void addExam(Exam exam){
        if (exam != null){
            exams.add(exam);
        }
    }

    public Student(Integer id, String name){
        this.id = id;
        this.name = name;
    }

    public Student(){

    }

    public Double calculateAverageScore(){
        Double average = 0.0;
        var count = 0;
        for (Exam exam : exams){
            if (exam != null){
                average += exam.getScore();
                count++;
            }
        }
        return average/count;
    }

    public Boolean hasPassedAllExams(){
        if (exams.isEmpty() == false){
            for(Exam exam : exams){
                if (exam.getScore() < 60){
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public Boolean isPassing(){
        if (this.calculateAverageScore() >= 60 || this.hasPassedAllExams() == true){
            return true;
        }
        return false;
    }

    public void studentToString(){
        System.out.println("Student ID: " + this.id);
        System.out.println("Student name: " + this.name);
        System.out.println("Exams: ");
        System.out.println("=========================");
        for (Exam exam : exams){
            exam.examToString();
        }
        System.out.println("=========================");
        System.out.println("Is passing: " + this.isPassing());
    }
}
