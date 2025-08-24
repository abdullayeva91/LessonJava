package UniversityManagementSystem;

import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class StudentMain {
    public static void main(String[] args) {
        University university = new University();
        Student student1 = new Student("Leyla",90, new ArrayList<>(),new ArrayList<>());
        Student student2 = new Student("Gulay",95, new ArrayList<>(), new ArrayList<>());
        Student student3 = new Student("Aysel",75, new ArrayList<>(), new ArrayList<>());

        student1.addBook(new Book("Ali ve Nino", "Qurban Seid",1937));
        student1.addMovie(new Movie("Inception","Sci Fi",2014));

        student2.addBook(new Book("The little prince","Antonie de Saint-Exupery",1943));
        student2.addMovie(new Movie("Harry Poter","Fantastika",2001));

        student3.addBook(new Book("Brave New World","Aldous Huxley",1932));
        student3.addMovie(new Movie("Paddington","Komediya",2014));

        university.addStudent(student1);
        university.addStudent(student2);
        university.addStudent(student3);

        Scanner scanner=new Scanner(System.in);
        System.out.println("Axtardiginiz telebe adini daxil edin ");
        String searchName= scanner.nextLine();
         try {
             Student foundStudent=university.findStudentByName(searchName);
             System.out.println("Telebe tapildi");
             foundStudent.printInfo();
         }catch (NoSuchElementException e){
             System.out.println(e.getMessage());

         }finally {
             System.out.println("Proqram davam edir");
         }
         university.printAllStudent();
    }
}
