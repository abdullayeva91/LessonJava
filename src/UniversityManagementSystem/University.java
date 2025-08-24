package UniversityManagementSystem;

import java.util.ArrayList;
import java.util.NoSuchElementException;

public class University {
    ArrayList<Student> students;

    public University() {
        students = new ArrayList<>();
    }
    public void addStudent(Student student){
        students.add(student);

    }
    public Student findStudentByName(String name){
        for (Student student: students){
            if (student.getName().equalsIgnoreCase(name)){
                return student;
            }
        }
        throw new NoSuchElementException("Telebe"+ name+ " tapilmadi");
    }
    public  void printAllStudent(){
        System.out.println(" Butun telebeler");
        if (students.isEmpty()){
            System.out.println("Telebe tapilmadi");
        }else {
            for (Student student : students){
                student.printInfo();
            }
        }
    }
}
