public class Department {
    private String name;
    private Employee boss;

    public Department(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Название отдела не может быть пустым");
        }
        this.name = name.trim();
    }

    public String getName() {
        return name;
    }

    public Employee getBoss() {
        return boss;
    }

    void setBoss(Employee boss) {
        this.boss = boss;
    }
}
