package by.snow.model;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Класс, представляющий багет.
 *
 * @author Snow
 * @version 1.0
 */
public class Baguette extends Bun {
    private int crustThickness;

    public Baguette(int crustThickness, double price, List<String> ingredients, LocalDateTime creationTime) {
        super(price, ingredients, creationTime);
        this.crustThickness = crustThickness;
    }

    public int getCrustThickness() {
        return crustThickness;
    }

    @Override
    public String toString() {
        return "Багет -> " + super.toString() + ", Толщина корочки: " + crustThickness + " мм";
    }
}