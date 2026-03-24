package product;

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

    @Override
    public String toString() {
        return String.format("(%f, %f)", x, y);
    }
}