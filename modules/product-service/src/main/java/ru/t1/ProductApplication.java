package ru.t1;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@RequiredArgsConstructor
@SpringBootApplication
public class ProductApplication /*implements CommandLineRunner*/ {

/*    private final UserService userService;
    private final ProductService productService;*/

    public static void main(String[] args) {
        SpringApplication.run(ProductApplication.class, args);
    }

/*    @Override
    public void run(String... args) {
        System.out.println("\n========== ЗАПУСК ОПЕРАЦИЙ ==========\n");

        // 1. Создание
        UserDto alice = userService.createUser("alice");
        UserDto bob = userService.createUser("bob");
        System.out.printf("Созданы: %s, %s%n", alice, bob);

        // 2. Получение по ID
        System.out.println("Пользователь с ID 1: " + userService.getUserById(1L));

        // 3. Все пользователи
        List<UserDto> allUsers = userService.getAllUsers();
        System.out.println("Все пользователи: " + allUsers);

        // 4. Обновление
        alice.setUsername("alice_wonderland");
        UserDto updated = userService.updateUser(alice);
        System.out.println("Обновлён: " + updated);

        // 5. Поиск по шаблону
        List<UserDto> found = userService.searchUsers("alice");
        System.out.println("Найдено по 'alice': " + found);

        // 6. Удаление
        boolean deleted = userService.deleteUser(bob.getId());
        System.out.printf("Удалён пользователь с ID %s: %s%n", bob.getId(), deleted);

        // 7. Финальный список
        System.out.println("Финальные пользователи: " + userService.getAllUsers());

        UserDto user = userService.createUser("john_doe");

        ProductDto account = new ProductDto(null,
                        "ACC-001",
                        new BigDecimal("10000.00"),
                        ProductType.ACCOUNT,
                        user.getId());
        productService.save(account);

        ProductDto card = new ProductDto();
        card.setAccountNumber("CARD-001");
        card.setBalance(new BigDecimal("5000.00"));
        card.setProductType(ProductType.CARD);
        card.setUserId(user.getId());
        productService.save(card);

        System.out.println("Продукты пользователя: " + productService.getAllByUserId(user.getId()));

        System.out.println("\n========== КОНЕЦ ==========\n");
    }*/
}