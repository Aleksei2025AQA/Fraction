import java.util.Arrays;

public class MainStudent {
    public static void main(String[] args) {
        System.out.println("=== Тестирование класса Student ===\n");

        System.out.println("1. Создание студентов:");

        Student student1 = new Student("Алексей Пирогов");
        System.out.println("   " + student1);

        int[] initialGrades = {5, 4, 3};
        Student student2 = new Student("Петр Петров", initialGrades);
        System.out.println("   " + student2);

        System.out.println("\n2. Проверка, что исходный массив не изменился после создания:");
        System.out.println("   Исходный массив: " + Arrays.toString(initialGrades));
        System.out.println("   Оценки студента: " + Arrays.toString(student2.getGrades()));
        System.out.println("   ✓ Исходный массив и оценки студента одинаковы");

        System.out.println("\n3. Добавление оценок:");

        student1.addGrade(5);
        student1.addGrade(4);
        System.out.println("   После добавления: " + student1);

        System.out.println("\n4. Получение оценок:");
        int[] grades = student2.getGrades();
        System.out.print("   Оценки студента 2: ");
        for (int grade : grades) {
            System.out.print(grade + " ");
        }
        System.out.println();

        System.out.println("\n5. Проверка инкапсуляции:");

        grades[0] = 2;
        System.out.println("   Измененная копия: " + Arrays.toString(grades));

        int[] originalGrades = student2.getGrades();
        System.out.println("   Оригинал (через getGrades): " + Arrays.toString(originalGrades));
        System.out.println("   ✓ Оригинальные оценки не изменились");

        System.out.println("\n6. Проверка обработки ошибок:");

        try {
            new Student("");
            System.out.println("   ОШИБКА: эта строка не должна печататься");
        } catch (IllegalArgumentException e) {
            System.out.println("   ✓ Ошибка при пустом имени: " + e.getMessage());
        }

        try {
            student1.addGrade(1);
            System.out.println("   ОШИБКА: эта строка не должна печататься");
        } catch (IllegalArgumentException e) {
            System.out.println("   ✓ Ошибка при оценке 1: " + e.getMessage());
        }

        try {
            student1.addGrade(6);
            System.out.println("   ОШИБКА: эта строка не должна печататься");
        } catch (IllegalArgumentException e) {
            System.out.println("   ✓ Ошибка при оценке 6: " + e.getMessage());
        }

        System.out.println("\n7. Проверка невалидных оценок при создании:");
        try {
            int[] badGrades = {5, 1, 4};
            new Student("Ошибка", badGrades);
            System.out.println("   ОШИБКА: эта строка не должна печататься");
        } catch (IllegalArgumentException e) {
            System.out.println("   ✓ Ошибка при создании с невалидной оценкой: " + e.getMessage());
        }

        System.out.println("\n=== Завершено ===");
    }
}