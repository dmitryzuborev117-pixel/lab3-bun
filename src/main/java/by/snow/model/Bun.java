package by.snow.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Абстрактный базовый класс, описывающий булку.
 *
 * @author Snow
 * @version 1.0
 */
public abstract class Bun {
    private double price;
    private List<String> ingredients;
    private LocalDateTime creationTime;

    public Bun(double price, List<String> ingredients) {
        this(price, ingredients, LocalDateTime.now());
    }

    public Bun(double price, List<String> ingredients, LocalDateTime creationTime) {
        this.price = price;
        this.ingredients = new ArrayList<>(ingredients);
        this.creationTime = creationTime;
    }

    /**
     * Добавить ингредиент отдельно.
     */
    public void addIngredient(String ingredient) {
        this.ingredients.add(ingredient);
    }

    public double getPrice() {
        return price;
    }

    public List<String> getIngredients() {
        return ingredients;
    }

    public LocalDateTime getCreationTime() {
        return creationTime;
    }

    @Override
    public String toString() {
        return String.format("Цена: %.2f, Ингредиенты: %s, Дата создания: %s",
                price, ingredients, creationTime);
    }
}