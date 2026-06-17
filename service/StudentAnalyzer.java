package service;

import model.Student;

import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StudentAnalyzer {

    public static double averageMarks(List<Student> students) {

        return students
                .stream()
                .mapToInt(Student::getMarks)
                .average()
                .orElse(0);

    }

    public static Student topper(List<Student> students) {

        return students
                .stream()
                .max(Comparator.comparing(Student::getMarks))
                .orElse(null);

    }
    public static String calculateGrade(int marks) {

    if (marks >= 90)
        return "A";

    if (marks >= 75)
        return "B";

    if (marks >= 40)
        return "C";

    return "F";
    }
    public static List<Student> failedStudents(
        List<Student> students) {

    return students
            .stream()
            .filter(s -> s.getMarks() < 40)
            .toList();

    }
    public static Map<String, List<Student>>
groupByGrade(List<Student> students) {

    return students
            .stream()
            .collect(
                    Collectors.groupingBy(
                            s ->
                            calculateGrade(
                                    s.getMarks()
                            )
                    )
            );

    }
    public static DoubleSummaryStatistics
getStatistics(
        List<Student> students
) {

    return students
            .stream()
            .collect(

                    Collectors
                            .summarizingDouble(
                                    Student::getMarks
                            )

            );

    }

}