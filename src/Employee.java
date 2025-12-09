public class Employee {
    private String name;
    private Department department;

    public Employee(String name, Department department) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя сотрудника не может быть пустым");
        }
        if (department == null) {
            throw new IllegalArgumentException("Отдел не может быть null");
        }

        this.name = name.trim();
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public Department getDepartment() {
        return department;
    }

    public void promoteToBoss() {
        if (department.getBoss() != this) {
            department.setBoss(this);
        }
    }

    public void transferTo(Department newDepartment) {
        if (newDepartment == null) {
            throw new IllegalArgumentException("Новый отдел не может быть null");
        }

        if (department.getBoss() == this) {
            department.setBoss(null);
        }

        this.department = newDepartment;
    }

    @Override
    public String toString() {
        if (department.getBoss() == this) {
            return name + " начальник отдела " + department.getName();
        } else {
            Employee boss = department.getBoss();
            if (boss != null) {
                return name + " работает в отделе " + department.getName() +
                        ", начальник которого " + boss.getName();
            } else {
                return name + " работает в отделе " + department.getName() +
                        ", начальник которого не назначен";
            }
        }
    }
}
