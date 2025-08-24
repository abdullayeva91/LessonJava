package UniversityManagementSystem;

import java.util.ArrayList;

public class Student {
    private String name;
    private double grade;
    private ArrayList<String> books;
    private ArrayList<Movie> movies;

    public Student(String name, double grade, ArrayList<Book> books, ArrayList<Movie> movies) {
        this.name = name;
        this.grade = grade;
        this.books = new ArrayList<>();
        this.movies = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }

    public ArrayList<String> getBooks() {
        return books;
    }

    public void setBooks(ArrayList<String> books) {
        this.books = books;
    }

    public ArrayList<Movie> getMovies() {
        return movies;
    }

    public void setMovies(ArrayList<Movie> movies) {
        this.movies = movies;
    }
    public void addBook(String book){
        books.add(book);
    }
    public  void addMovie(Movie movie){
        movies.add(movie);
    }
    public void printInfo(){
        System.out.println("Student"+name+"Grade"+ grade);
        System.out.println("Books");
        if (books.isEmpty()){
            System.out.println("Kitab oxumayib");
        }else {
            for (String book:books){
                System.out.println("  "+ book);
            }
        }
        System.out.println("Izlediyi filmler");
        if (movies.isEmpty()){
            System.out.println("Film izlenmiyib");
        }else {
            for (Movie movie :movies){
                System.out.println("  "+ movie);
            }
        }
        System.out.println();
    }

    public void addBook(Book book) {
    }
}
