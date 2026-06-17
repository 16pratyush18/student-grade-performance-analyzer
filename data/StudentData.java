package data;

import model.Student;

import java.util.Arrays;
import java.util.List;

public class StudentData {

    public static List<Student> getStudents() {

        return Arrays.asList(
                new Student(1,"Rahul",89),
                new Student(2,"Priya",76),
                new Student(3,"Amit",45),
                new Student(4,"Neha",95),
                new Student(5,"Karan",32),
                new Student(6,"Sneha",84)
        );

    }

}