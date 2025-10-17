import java.util.*;

class StudentNotFoundException extends Exception {
    public StudentNotFoundException(String message) {
        super(message);
    }
}

class LowGradeException extends Exception {
    public LowGradeException(String message) {
        super(message);
    }
}

public class Main {
    public static int findGrade(Map<String, Integer> grades, String student)
            throws StudentNotFoundException, LowGradeException {
        if (!grades.containsKey(student)) throw new StudentNotFoundException("Студент " + student + " не найден!");
        int grade = grades.get(student);
        if (grade < 50) throw new LowGradeException("У студента " + student + " низкая оценка: " + grade);
        return grade;
    }

    public static void main(String[] args) {
        Map<String, Integer> grades = new HashMap<>();
        grades.put("Анна", 92);
        grades.put("Михаил", 38);
        grades.put("София", 76);

        String[] students = {"Анна", "Михаил", "Иван"};

        for (String student : students) {
            try {
                int grade = findGrade(grades, student);
                System.out.println("Оценка студента " + student + ": " + grade);
            } catch (StudentNotFoundException e) {
                System.out.println("Ошибка: " + e.getMessage());
            } catch (LowGradeException e) {
                System.out.println("Предупреждение: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Неизвестная ошибка: " + e.getMessage());
            }
        }
    }
}