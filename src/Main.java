public class Main {
    public static void main(String[] args) {
        Book book = new Book();

        // Наполнение книги сотрудниками
        book.addEmployee(new Employee("Иванов И. И.", 1, 100.0));
        book.addEmployee(new Employee("Петров П. П.", 1, 160.0));
        book.addEmployee(new Employee("Сидоров С. С.", 2, 300.0));
        book.addEmployee(new Employee("Кузнецов А. А.", 3, 400.0));
        book.addEmployee(new Employee("Попова Е. В.", 1, 120.0));

        // 1. Вывод всех
        book.printAllEmployees();

        // 2. Средняя зарплата (считает до первого null, то есть по первым 5 сотрудникам)
        System.out.printf("%nСредняя зарплата: %.2f%n%n", book.getAverageSalary());

        // 3. Вывод налогов
        book.printTaxes("PROPORTIONAL");
        book.printTaxes("PROGRESSIVE");

        // 4. Индексация 1-го отдела на 10%
        book.indexSalaryByDepartment(1, 10.0);
        System.out.println("%n--- После индексации 1-го отдела на 10% ---");
        book.printAllEmployees();

        // 5. Поиск первого сотрудника в отделе 1 с зарплатой > 120
        System.out.println();
        book.printFirstWithHigherSalary(1, 120.0);

        // 6. Вывод первых 2 сотрудников с зарплатой < 200
        System.out.println();
        book.printFirstNEmpWithLowerSalary(200.0, 2);

        // 7. Проверка бухучета (поиск по зарплате)
        System.out.println();
        // У "Кузнецова" зарплата 400. Создаем объект с другой информацией, но такой же зарплатой
        Employee fakeEmployee = new Employee("Незнакомец", 5, 400.0);
        System.out.println("Есть ли сотрудник с зарплатой 400.0? " + book.hasEmployeeBySalary(fakeEmployee));
    }
}
