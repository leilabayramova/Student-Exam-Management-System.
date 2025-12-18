package newexamtask;

import java.util.Scanner;

import static java.lang.Integer.parseInt;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentService studentService = new StudentService();
        while (true) {
            System.out.println("\n====== STUDENT EXAM MANAGEMENT SYSTEM ======");
            System.out.println("1. Add student");
            System.out.println("2. Add exam to student");
            System.out.println("3. Show all students");
            System.out.println("4. Show pass/fail status");
            System.out.println("5. Show top student");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");

            System.out.print("Choose option: ");
            String choiceInput = sc.nextLine();

            if (choiceInput.isEmpty()) {
                System.out.println("Please enter a number!");
                continue;
            }

            int choice = Integer.parseInt(choiceInput);



            switch (choice) {

                case 1:
                    System.out.print("Student ID: ");
                    Integer id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Student Name: ");
                    String name = sc.nextLine();
                    studentService.addStudent(new Student(name, id));
                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    System.out.println("Student ID: :");
                    Integer id2 = sc.nextInt();
                    sc.nextLine();

                    Student student = studentService.findStudentById(id2);
                    if (student == null) {
                        System.out.println("Student not found!");
                        break;
                    }
                    System.out.print("Subject: ");
                    String subject = sc.nextLine();

                    System.out.println("Score:");
                    double score = sc.nextDouble();
                    student.addExam(new Exam(subject, score));
                    System.out.println("Exam added successfully!");
                    break;
                case 3:
                    for (Student student2 : studentService.getStudents())
                        System.out.println(student2);
                    break;
                    case 4: studentService.printStudentsWithStatus();
                    break;
                    case 5:
                        Student top = studentService.findTopStudents();
                                if (top == null) {
                                    System.out.println("Top students not found!");
                                } else
                                    System.out.println("Top students found!");
                        System.out.println("Top students: " + top);

                case 0:
                        System.exit(0);
                        return;

                        default:
                            System.out.println("Invalid input!");
            }

            }


        }
    }
