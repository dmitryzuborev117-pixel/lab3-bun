package by.snow;

import by.snow.model.*;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.List;

/**
 * Главный класс консольного приложения для работы с иерархией булок.
 *
 * @author Snow
 */
public class Main {
    public static void main(String[] args) {
        LocalDateTime now = LocalDateTime.now().withNano(0);

        // Создаем 10 объектов с разным временем выпечки
        List<Bun> buns = Arrays.asList(
                new Croissant("шоколад", 2.50,
                        Arrays.asList("мука", "масло", "сахар"), now),
                new Croissant("вишня", 2.80,
                        Arrays.asList("мука", "масло", "вишня"), now.minusMinutes(5)),
                new Baguette(5, 3.20,
                        Arrays.asList("мука", "вода", "дрожжи"), now.minusMinutes(10)),
                new Baguette(7, 3.50,
                        Arrays.asList("мука", "вода", "дрожжи"), now.minusMinutes(5)),
                new CinnamonRoll("сахарная", 4.00,
                        Arrays.asList("мука", "корица", "сахар", "масло"), now.minusMinutes(5)),
                new CinnamonRoll("карамельная", 4.30,
                        Arrays.asList("мука", "корица", "карамель"), now.minusMinutes(20)),
                new Croissant("сыр", 3.00,
                        Arrays.asList("мука", "масло", "сыр"), now.minusMinutes(1)),
                new Baguette(4, 2.90,
                        Arrays.asList("мука", "вода", "соль"), now.minusMinutes(15)),
                new CinnamonRoll("белковая", 4.10,
                        Arrays.asList("мука", "корица", "яйцо"), now.minusMinutes(5)),
                new Baguette(6, 3.70,
                        Arrays.asList("мука", "вода", "дрожжи"), now.minusMinutes(30))
        );

        // Пункт 4: ингредиенты можно добавить отдельно
        buns.get(3).addIngredient("перец");
        buns.get(7).addIngredient("перец");

        System.out.println("=== 1. ВСЕ СОЗДАННЫЕ БУЛКИ (" + buns.size() + " шт.) ===");
        buns.forEach(System.out::println);

        System.out.println("\n=== 2. БУЛКИ, СОЗДАННЫЕ РОВНО 5 МИНУТ НАЗАД ===");
        buns.stream()
                .filter(b -> ChronoUnit.MINUTES.between(b.getCreationTime(), now) == 5)
                .forEach(System.out::println);

        System.out.println("\n=== 3. БУЛКИ, СОДЕРЖАЩИЕ ПЕРЕЦ ===");
        buns.stream()
                .filter(b -> b.getIngredients().stream()
                        .anyMatch(i -> i.equalsIgnoreCase("перец")))
                .forEach(System.out::println);
    }
}