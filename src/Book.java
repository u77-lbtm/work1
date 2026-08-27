public class Book {
    // Поле-хранилище на 10 записей
    private final Employee[] employees = new Employee[10];

    // Добавление сотрудника в первую свободную ячейку
    public void addEmployee(Employee employee) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                employees[i] = employee;
                return;
            }
        }
        System.out.println("Ошибка: Книга сотрудников заполнена!");
    }

    // 1. Вывод всех сотрудников (пропуск null) через for-each и toString
    public void printAllEmployees() {
        System.out.println("--- Список всех сотрудников ---");
        for (Employee emp : employees) {
            if (emp != null) {
                System.out.println(emp.toString());
            }
        }
    }

    // 2. Среднее значение зарплат (счетчик до первого null)
    public double getAverageSalary() {
        double sum = 0;
        int count = 0;
        for (Employee emp : employees) {
            if (emp == null) {
                break; // Останавливаемся на первом null по условию
            }
            sum += emp.getSalary();
            count++;
        }
        return count == 0 ? 0 : sum / count;
    }

    // 3. Вычисление налогов (с использованием switch)
    public void printTaxes(String taxType) {
        System.out.println("--- Расчет налогов по схеме " + taxType + " ---");
        for (Employee emp : employees) {
            if (emp == null) continue;

            double tax = 0;
            switch (taxType) {
                case "PROPORTIONAL":
                    tax = emp.getSalary() * 0.13;
                    break;
                case "PROGRESSIVE":
                    double salary = emp.getSalary();
                    if (salary <= 150) {
                        tax = salary * 0.13;
                    } else if (salary <= 350) {
                        tax = salary * 0.17;
                    } else {
                        tax = salary * 0.21;
                    }
                    break;
                default:
                    System.out.println("Неизвестный тип налога: " + taxType);
                    return;
            }
            System.out.printf("Сотрудник: %s, Налог: %.2f%n", emp.getFullName(), tax);
        }
    }

    // 4. Индексация зарплаты отдела на заданный процент (с использованием continue)
    public void indexSalaryByDepartment(int department, double percent) {
        for (Employee emp : employees) {
            if (emp == null || emp.getDepartment() != department) {
                continue; // Пропускаем тех, чья зарплата не меняется
            }
            double currentSalary = emp.getSalary();
            double newSalary = currentSalary * (1 + percent / 100);

            // Валидация на верхнюю границу в 450
            if (newSalary > 450) newSalary = 450;
            emp.setSalary(newSalary);
        }
    }

    // 5. Поиск первого сотрудника в отделе с зарплатой выше указанной (с использованием break)
    public void printFirstWithHigherSalary(int department, double wage) {
        System.out.printf("--- Поиск в отделе %d с зарплатой > %.2f ---%n", department, wage);
        boolean found = false;
        for (int i = 0; i < employees.length; i++) {
            Employee emp = employees[i];
            if (emp != null && emp.getDepartment() == department && emp.getSalary() > wage) {
                System.out.print("Порядковый номер в списке (индекс): " + i + ", ");
                emp.printShortInfo();
                found = true;
                break; // Нашли первого и прерываем цикл
            }
        }
        if (!found) {
            System.out.println("Сотрудник не найден.");
        }
    }

    // 6. Вывод первых N сотрудников с зарплатой меньше wage (с использованием while и break)
    public void printFirstNEmpWithLowerSalary(double wage, int employeeNumber) {
        System.out.printf("--- Первые %d сотрудников с зарплатой < %.2f ---%n", employeeNumber, wage);
        int i = 0;
        int countFound = 0;

        while (i < employees.length) {
            Employee emp = employees[i];
            if (emp != null && emp.getSalary() < wage) {
                emp.printShortInfo();
                countFound++;
            }
            if (countFound == employeeNumber) {
                break; // Достигли нужного количества, выходим
            }
            i++;
        }
        if (countFound == 0) {
            System.out.println("Сотрудники не найдены.");
        }
    }

    // 7. Проверка наличия сотрудника по правилам бухучета (через equals по зарплате)
    public boolean hasEmployeeBySalary(Employee targetEmployee) {
        for (Employee emp : employees) {
            if (emp != null && emp.equals(targetEmployee)) {
                return true;
            }
        }
        return false;
    }
}
