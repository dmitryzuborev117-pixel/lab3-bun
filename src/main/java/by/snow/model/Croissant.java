package by.snow.model;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Класс, представляющий круассан.
 *
 * @author Snow
 * @version 1.0
 */
public class Croissant extends Bun {
    private String filling;

    public Croissant(String filling, double price, List<String> ingredients, LocalDateTime creationTime) {
        super(price, ingredients, creationTime);
        this.filling = filling;
    }

    public String getFilling() {
        return filling;
    }

    @Override
    public String toString() {
        return "Круассан -> " + super.toString() + ", Начинка: " + filling;
    }
}