package by.snow.model;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Класс, представляющий плюшку с корицей.
 *
 * @author Snow
 * @version 1.0
 */
public class CinnamonRoll extends Bun {
    private String glaze;

    public CinnamonRoll(String glaze, double price, List<String> ingredients, LocalDateTime creationTime) {
        super(price, ingredients, creationTime);
        this.glaze = glaze;
    }

    public String getGlaze() {
        return glaze;
    }

    @Override
    public String toString() {
        return "Плюшка -> " + super.toString() + ", Глазурь: " + glaze;
    }
}