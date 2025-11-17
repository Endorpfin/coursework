public class EmployeeBook {
    private Employee[] employees = new Employee[10];

    public boolean addEmployee(Employee employee) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                employees[i] = employee;
                return true;
            }
        }
        return false;
    }

    public void printAllEmployees() {
        for (Employee employee : employees) {
            if (employee != null) {
                System.out.println(employee.toString());
            }
        }
    }

    public double calculateAverageSalary() {
        int totalSalary = 0;
        int count = 0;

        for (Employee employee : employees) {
            if (employee != null) {
                totalSalary += employee.getSalary();
                count++;
            }
        }

        if (count == 0) {
            return 0; // чтобы не делить на ноль
        }

        return (double) totalSalary / count;
    }

    public double calculateTaxes(String taxType) {
        double totalTaxes = 0;

        for (Employee employee : employees) {
            if (employee == null) continue;

            double salary = employee.getSalary();
            switch (taxType) {
                case "PROPORTIONAL":
                    totalTaxes += salary * 0.13;
                    break;
                case "PROGRESSIVE":
                    if (salary <= 150) {
                        totalTaxes += salary * 0.13;
                    } else if (salary <= 350) {
                        totalTaxes += salary * 0.17;
                    } else {
                        totalTaxes += salary * 0.21;
                    }
                    break;
                default:
                    System.out.println("Неизвестный тип налога: " + taxType);
                    return 0;
            }
        }

        return totalTaxes;
    }

    public void indexSalaryByDepartment(int department, double percent) {
        for (Employee employee : employees) {
            if (employee == null) continue;

            if (employee.getDepartment() != department) {
                continue;
            }

            int currentSalary = employee.getSalary();
            int newSalary = (int) (currentSalary + currentSalary * percent / 100);
            employee.setSalary(newSalary);
        }
    }

    public void printFirstEmployeeWithSalaryGreaterThan(int department, int minSalary) {
        for (int i = 0; i < employees.length; i++) {
            Employee employee = employees[i];

            if (employee == null) {
                break;
            }

            if (employee.getDepartment() != department || employee.getSalary() <= minSalary) {
                continue;
            }

            System.out.println("Найден сотрудник на позиции " + (i + 1) + ":");
            employee.printShortInfo();
            return;
        }

        System.out.println("Сотрудников подходящих по критерию не найдено.");
    }

    public void printEmployeesWithSalaryLessThan(int wage, int employeeNumber) {
        int i = 0;
        int found = 0;

        while (i < employees.length && found < employeeNumber) {
            Employee employee = employees[i];

            if (employee == null) {
                break;
            }

            if (employee.getSalary() < wage) {
                employee.printShortInfo();
                found++;
            }

            i++;
        }

        if (found == 0) {
            System.out.println("Сотрудников с зарплатой меньше " + wage + " не найдено.");
        }
    }

    public boolean containsEmployee(Employee target) {
        for (Employee employee : employees) {
            if (employee == null) continue;
            if (employee.equals(target)) {
                return true;
            }
        }
        return false;
    }

    public Employee getEmployeeById(int id) {
        for (Employee employee : employees) {
            if (employee == null) continue;
            if (employee.getId() == id) {
                return employee;
            }
        }
        return null;
    }


}