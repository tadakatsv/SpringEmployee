package org.example.app;

import org.example.app.config.AppConfig;
import org.example.app.controller.EmployeeController;
import org.example.app.entity.Employee;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Scanner;

public class App {

    private static final Scanner scanner = new Scanner(System.in);


    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);
    onEmployeeUtil(context);
    context.close();
    }

    public static void onEmployeeUtil(AnnotationConfigApplicationContext context) {
        // 1. Отримання ббіна контролера зі Spring IoC контейнеру
        // Використовуємо ім'я, яке ти вказав у @Controller("EmployeeController")
        EmployeeController employeeController =
                context.getBean("EmployeeController", EmployeeController.class);

        // 2. Створення даних (імітація роботи барбершопу)
        // Використовуємо твій конструктор: (firstName, lastName, position, phone)
        String empCreated1 = employeeController.create(
                new Employee("Mikhailo", "Chekmariov", "Senior Barber", "093-111-22-33"));
        getOutput("\n>> Barber 1 created: " + empCreated1);

        String empCreated2 = employeeController.create(
                new Employee("John", "Doe", "Junior Barber", "095-444-55-66"));
        getOutput(">> Barber 2 created: " + empCreated2);

        String empCreated3 = employeeController.create(
                new Employee("Alex", "Smith", "Top Barber", "097-777-88-99"));
        getOutput(">> Barber 3 created: " + empCreated3);

        // 3. Отримання списку всіх співробітників
        getOutput("\n>> Current Barber List:\n" + employeeController.getAll());

        // 4. Пошук за ID
        System.out.print("\n>> Enter Employee ID to find: ");
        Long empId = scanner.nextLong();
        getOutput(">> Search result: " + employeeController.getById(empId));

        // 5. Оновлення даних (наприклад, підвищення Junior до Middle)
        System.out.print("\n>> Enter Employee ID to update: ");
        Long updateId = scanner.nextLong();

        Employee updateData = new Employee();
        updateData.setId(updateId); // Обов'язково, бо твій репозиторій перевіряє hasId()
        updateData.setFirstName("John");
        updateData.setLastName("Doe");
        updateData.setPosition("Middle Barber"); // Змінюємо позицію
        updateData.setPhone("095-444-55-66");

        getOutput(">> Update result: " + employeeController.update(updateData));
        getOutput("\n>> List after update:\n" + employeeController.getAll());

        // 6. Видалення співробітника
        System.out.print("\n>> Enter Employee ID to delete: ");
        Long deleteId = scanner.nextLong();
        getOutput(">> Delete result: " + employeeController.deleteById(deleteId));

        // 7. Фінальна перевірка даних
        getOutput("\n>> Final Barber List:\n" + employeeController.getAll());
    }

    public static void getOutput(String output) {
        System.out.println(output);
    }
}
