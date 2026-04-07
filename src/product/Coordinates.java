package product;

import java.util.Locale;

public class Coordinates {
    private Float x;
    private Double y;

    public Coordinates(Float x, Double y) {
        this.x = x;
        this.y = y;
    }

    public Float getX() { return x; }
    public Double getY() { return y; }

    public void setX(Float x) { this.x = x; }
    public void setY(Double y) { this.y = y; }

    /**
     * Преобразует координаты в CSV строку (2 поля).
     * Использует точку как десятичный разделитель.
     */
    public String toCsvString() {
        return String.format(Locale.US, "%f,%f", x, y);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Coordinates{x=%f, y=%f}", x, y);
    }
}