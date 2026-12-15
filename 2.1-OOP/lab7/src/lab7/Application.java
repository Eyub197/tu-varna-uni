package lab7;

public class Application {

    void main() {

        Employee[] employees = new Employee[1000];

        for (int i = 0; i < employees.length; i++) {
            employees[i] = new Employee("Ivan", "Ivanov", "Ivanov", 1000, "Developer");
        }
    }
}
