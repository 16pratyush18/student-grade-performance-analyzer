import data.StudentData;
import model.Student;
import service.StudentAnalyzer;

import java.util.DoubleSummaryStatistics;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Student> students =
                StudentData.getStudents();

        System.out.println("\n===== REPORT =====");

        students.forEach(student -> {

            System.out.println(
                    student.getName()
                    + " | Marks: "
                    + student.getMarks()
                    + " | Grade: "
                    + StudentAnalyzer
                    .calculateGrade(
                            student.getMarks()
                    )
            );

        });

        System.out.println(
                "\nAverage: "
                + StudentAnalyzer
                .averageMarks(students)
        );

        System.out.println(
                "Topper: "
                + StudentAnalyzer
                .topper(students)
        );

        System.out.println(
                "\nFailed Students:"
        );

        StudentAnalyzer
                .failedStudents(students)
                .forEach(System.out::println);

    DoubleSummaryStatistics stats =
        StudentAnalyzer
                .getStatistics(
                        students
                );

System.out.println("\n===== ANALYTICS =====");

System.out.println("Total Students: "+ stats.getCount());

System.out.println("Average Marks: "+ stats.getAverage());

System.out.println("Highest Marks: "+ stats.getMax());

System.out.println("Lowest Marks: "+ stats.getMin());

System.out.println("Total Marks: "+ stats.getSum());

}
}