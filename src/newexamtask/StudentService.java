package newexamtask;

import java.util.ArrayList;

public class StudentService {
    public ArrayList<Student> students = new ArrayList<Student>();

    public StudentService() {

    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public Student findStudentById(Integer id) {
        for (Student student : students) {
            if (student.getId().equals(id)) {
                return student;
            }

        }
        return null;
    }

    public Student findTopStudents() {
        Student topStudent = null;
        double highestScore = 0;

        for (Student student : students) {
            double avg = student.calculateAverageScore();
            if (avg > highestScore && avg > 0) {
                highestScore = avg;
                topStudent = student;
            }

        }
        return topStudent;
    }



    public void printStudentsWithStatus() {
        for (Student student : students) {
            System.out.println(student.getName() + " - " + student.isPassed());
        }
    }
   public ArrayList<Student> getStudents() {
        return students;
   }
}