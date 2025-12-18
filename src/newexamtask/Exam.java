package newexamtask;

public class Exam {
    private String subjectName;
    private Double score;

    public Exam(String subjectName, Double score) {
        this.subjectName = subjectName;
        this.score = score;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }

    public Double getScore() {
        return score;
    }

    public void setScore(Double score) {
        this.score = score;
    }

    @Override
    public String toString() {
        return "Exam1{" +
                "subjectName='" + subjectName + '\'' +
                ", score=" + score +
                '}';
    }

    public Exam() {
    }

    public boolean isPassed() {
        return score >= 50;
    }
}