public class MainSquare {
    public static void main(String[] args) {
        System.out.println("=== Задание 2: Квадрат ===");

        Square square1 = new Square(10, 20, 5);
        Square square2 = new Square(30, 40, 8);
        Square square3 = new Square(0, 0, 3);

        System.out.println("Созданы квадраты:");
        System.out.println("1. " + square1);
        System.out.println("2. " + square2);
        System.out.println("3. " + square3);

        System.out.println("\nИзменяем состояние:");
        square1.setX(15);
        square1.setY(25);
        System.out.println("Квадрат 1 после изменений: " + square1);

        square2.setSideLength(12);
        System.out.println("Квадрат 2 после изменения стороны: " + square2);

        System.out.println("\nПроверка ошибок:");
        try {
            square3.setSideLength(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при изменении стороны: " + e.getMessage());
        }
        System.out.println("\n=== Программа завершена ===");
    }
}
