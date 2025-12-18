package newexamtask;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class Student {
    private Integer id;
    private String name;
    private ArrayList <Exam> exams = new ArrayList<>();


    public Student(String name, Integer id) {
        this.name = name;
        this.id = id;
    }

//    @Override
//    public String toString() {
//        return "Student{" +
//                "id=" + id +
//                ", name='" + name + '\'' +
//                '}';
//    }


    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", exams=" + exams +
                '}';
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Student() {
    }
    public void addExam(Exam exam) {
        exams.add(exam);
    }

    public double calculateAverageScore() {
        if  (exams.isEmpty()) {
            return 0;
        }

        double sum = 0;
        for (Exam exam : exams) {
            sum += exam.getScore();
        }
        return  sum / exams.size() ;
    }

    public boolean hasPassedAllExams() {
        if (exams.isEmpty()) {
            return false;
        }
        return  true;
    }

    public boolean isPassed() {
        if ( exams.isEmpty() ) {
            return false;
        }
        return calculateAverageScore() >=60 && hasPassedAllExams();

    }


}
