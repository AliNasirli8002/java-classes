package exam1;

public class Exam {
    private String subject;
    private Double score;

    public Exam(String subject, Double score){
        this.subject = subject;
        this.score = score;
    }
    
    public String getSubject(){
        return subject;
    }

    public void setSubject(String subject){
        this.subject = subject;
    }

    public Double getScore(){
        return score;
    }

    public void setScore(Double score){
        this.score = score;
    }
    
    public void examToString(){
        System.out.println(this.subject);
        System.out.println(this.score);
    }
}
