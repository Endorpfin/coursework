//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        EmployeeBook book = new EmployeeBook();

        System.out.println(book.addEmployee(new Employee("Иван Иванов", 1, 120)));
        System.out.println(book.addEmployee(new Employee("Петр Петров", 2, 200)));
        System.out.println(book.addEmployee(new Employee("Мария Кузнецова", 3, 180)));
        System.out.println(book.addEmployee(new Employee("Анна Смирнова", 4, 220)));
        System.out.println(book.addEmployee(new Employee("Дмитрий Волков", 5, 300)));
        System.out.println(book.addEmployee(new Employee("Сергей Егоров", 1, 140)));
        System.out.println(book.addEmployee(new Employee("Ольга Морозова", 2, 250)));
        System.out.println(book.addEmployee(new Employee("Наталья Белова", 3, 160)));
        System.out.println(book.addEmployee(new Employee("Алексей Фёдоров", 4, 350)));
        System.out.println(book.addEmployee(new Employee("Елена Соколова", 5, 130)));
        System.out.println(book.addEmployee(new Employee("Степан Степанов", 3, 250)));

        System.out.println("\nВсе сотрудники:");
        book.printAllEmployees();

        System.out.println("\nСредняя зарплата: " + book.calculateAverageSalary());
        System.out.println("Налоги (13%): " + book.calculateTaxes("PROPORTIONAL"));
        System.out.println("Налоги (прогрессивные): " + book.calculateTaxes("PROGRESSIVE"));

        System.out.println("\nИндексируем отдел 2 на 10%");
        book.indexSalaryByDepartment(2, 10);
        book.printAllEmployees();

        System.out.println("\nПоиск первого сотрудника из отдела 3 с зарплатой > 200");
        book.printFirstEmployeeWithSalaryGreaterThan(3, 200);

        System.out.println("\nПервые 2 сотрудника, у которых зарплата < 150:");
        book.printEmployeesWithSalaryLessThan(150, 2);

        System.out.println("\nПроверка сотрудника по зарплате:");
        Employee testEmployee = new Employee("Временный", 4, 200);
        System.out.println("Есть ли в книге? " + book.containsEmployee(testEmployee));

        System.out.println("\nПоиск по id 3:");
        Employee found = book.getEmployeeById(3);
        if (found != null) {
            found.printShortInfo();
        }
    }
}