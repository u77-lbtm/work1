import java.util.Objects;

public class Employee {
    private static int idCounter = 1;

    private final int id;
    private String fullName;
    private int department;
    private double salary;

    // Конструктор: все поля заполняются здесь, id берется из счетчика
    public Employee(String fullName, int department, double salary) {
        if (department < 1 || department > 5) {
            throw new IllegalArgumentException("Отдел должен быть от 1 до 5");
        }
        if (salary < 50 || salary > 450) {
            throw new IllegalArgumentException("Зарплата должна быть в интервале от 50 до 450");
        }
        this.id = idCounter++;
        this.fullName = fullName;
        this.department = department;
        this.salary = salary;
    }

    // Вывод только имени и зарплаты
    public void printShortInfo() {
        System.out.printf("Имя: %s, Зарплата: %.2f%n", fullName, salary);
    }

    // Контракт equals и hashCode переписан строго по зарплате для бухучета
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return Double.compare(employee.salary, salary) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(salary);
    }

    @Override
    public String toString() {
        return String.format("Employee{id=%d, ФИО='%s', отдел=%d, зарплата=%.2f}", id, fullName, department, salary);
    }

    // Геттеры и сеттеры
    public int getId() { return id; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public int getDepartment() { return department; }
    public void setDepartment(int department) {
        if (department < 1 || department > 5) throw new IllegalArgumentException("Отдел от 1 до 5");
        this.department = department;
    }
    public double getSalary() { return salary; }
    public void setSalary(double salary) {
        if (salary < 50 || salary > 450) throw new IllegalArgumentException("Зарплата от 50 до 450");
        this.salary = salary;
    }
}
