import java.util.Arrays;

public class Student {
    private String name;
    private int[] grades;

    public Student(String name) {
        this(name, new int[0]);
    }

    public Student(String name, int[] initialGrades) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя не может быть пустым");
        }
        this.name = name.trim();

        if (initialGrades == null) {
            this.grades = new int[0];
        } else {
            for (int grade : initialGrades) {
                if (grade < 2 || grade > 5) {
                    throw new IllegalArgumentException("Оценка должна быть от 2 до 5");
                }
            }
            this.grades = Arrays.copyOf(initialGrades, initialGrades.length);
        }
    }

    public void addGrade(int grade) {
        if (grade < 2 || grade > 5) {
            throw new IllegalArgumentException("Оценка должна быть от 2 до 5");
        }

        int[] newGrades = new int[grades.length + 1];
        System.arraycopy(grades, 0, newGrades, 0, grades.length);
        newGrades[grades.length] = grade;
        grades = newGrades;
    }

    public String getName() {
        return name;
    }

    public int[] getGrades() {
        return Arrays.copyOf(grades, grades.length);
    }

    @Override
    public String toString() {
        return name + ": " + Arrays.toString(grades);
    }
}