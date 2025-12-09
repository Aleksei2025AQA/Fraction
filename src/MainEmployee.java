public class MainEmployee {
    public static void main(String[] args) {
        System.out.println("=== Тестирование Сотрудники и Отделы ===\n");

        System.out.println("1. Создание отделов:");
        Department itDepartment = new Department("IT");
        Department hrDepartment = new Department("HR");
        System.out.println("   Отдел 1: " + itDepartment.getName());
        System.out.println("   Отдел 2: " + hrDepartment.getName());

        System.out.println("\n2. Создание сотрудников:");
        Employee employee1 = new Employee("Иван Иванов", itDepartment);
        Employee employee2 = new Employee("Петр Петров", itDepartment);
        Employee employee3 = new Employee("Анна Сидорова", hrDepartment);

        System.out.println("   " + employee1);
        System.out.println("   " + employee2);
        System.out.println("   " + employee3);

        System.out.println("\n3. Назначение начальников:");

        employee1.promoteToBoss();
        System.out.println("   После назначения Ивана начальником IT:");
        System.out.println("   " + employee1);
        System.out.println("   " + employee2);

        employee3.promoteToBoss();
        System.out.println("\n   После назначения Анны начальником HR:");
        System.out.println("   " + employee3);

        System.out.println("\n4. Перевод сотрудника в другой отдел:");
        System.out.println("   До перевода: " + employee2);

        employee2.transferTo(hrDepartment);
        System.out.println("   После перевода в HR: " + employee2);

        System.out.println("\n5. Проверка начальника IT отдела:");
        System.out.println("   Начальник IT отдела: " + itDepartment.getBoss().getName());
        System.out.println("   Отдел начальника: " + itDepartment.getBoss().getDepartment().getName());
        System.out.println("   ✓ Начальник работает в своем отделе");

        // 6. Обработка ошибок
        System.out.println("\n6. Проверка обработки ошибок:");

        try {
            new Employee("", itDepartment);
            System.out.println("   ОШИБКА: не должно быть создано");
        } catch (IllegalArgumentException e) {
            System.out.println("   ✓ Ошибка при пустом имени: " + e.getMessage());
        }

        try {
            new Employee("Ошибка", null);
            System.out.println("   ОШИБКА: не должно быть создано");
        } catch (IllegalArgumentException e) {
            System.out.println("   ✓ Ошибка при null отделе: " + e.getMessage());
        }

        try {
            new Department("");
            System.out.println("   ОШИБКА: не должно быть создано");
        } catch (IllegalArgumentException e) {
            System.out.println("   ✓ Ошибка при пустом названии отдела: " + e.getMessage());
        }

        try {
            employee1.transferTo(null);
            System.out.println("   ОШИБКА: не должно быть выполнено");
        } catch (IllegalArgumentException e) {
            System.out.println("   ✓ Ошибка при переводе в null отдел: " + e.getMessage());
        }

        System.out.println("\n=== Завершили на сегодня! ===");
    }
}
