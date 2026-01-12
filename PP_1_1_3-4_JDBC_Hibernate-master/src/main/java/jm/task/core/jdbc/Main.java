package jm.task.core.jdbc;

import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.service.UserService;
import jm.task.core.jdbc.service.UserServiceImpl;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        UserService userService = new UserServiceImpl();

        System.out.println("=== 1. СОЗДАНИЕ ТАБЛИЦЫ ===");
        userService.createUsersTable();

        System.out.println("\n=== 2. ДОБАВЛЕНИЕ 4 ПОЛЬЗОВАТЕЛЕЙ ===");
        userService.saveUser("Раднэр", "Муратов", (byte) 44);
        userService.saveUser("Савелий", "Крамаров", (byte) 42);
        userService.saveUser("Георгий", "Вицин", (byte) 38);
        userService.saveUser("Евгений", "Леонов", (byte) 51);

        System.out.println("\n=== 3. ПОЛУЧЕНИЕ ВСЕХ ПОЛЬЗОВАТЕЛЕЙ ===");
        List<User> allUsers = userService.getAllUsers();
        for (User user : allUsers) {
            System.out.println(user);
        }

        System.out.println("\n=== 4. ОЧИСТКА ТАБЛИЦЫ ===");
        userService.cleanUsersTable();

        System.out.println("\n=== 5. УДАЛЕНИЕ ТАБЛИЦЫ ===");
        userService.dropUsersTable();

        System.out.println("\n=== ПРОГРАММА УСПЕШНО ЗАВЕРШЕНА ===");
    }
}