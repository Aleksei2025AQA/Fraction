public class Main {
    public static void main(String[] args) {
        System.out.println("=== Тестирование класса Fraction ===\n");

        Fraction f1 = new Fraction(1, 3);
        Fraction f2 = new Fraction(2, 5);
        Fraction f3 = new Fraction(7, 8);

        System.out.println("1. Созданы дроби:");
        System.out.println("   f1 = " + f1);
        System.out.println("   f2 = " + f2);
        System.out.println("   f3 = " + f3);

        System.out.println("\n2. Вычисляем выражение: f1.sum(f2).sum(f3).minus(5)");
        Fraction finalResult = f1.sum(f2).sum(f3).minus(5);
        System.out.println("   f1.sum(f2).sum(f3).minus(5) = " + finalResult);

        System.out.println("\n=== Программа завершена ===");
    }
}