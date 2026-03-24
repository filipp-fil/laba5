package product;

public class Location {
    private Long x;
    private Double y;
    private Double z;
    private String name;

    public Location(Long x, Double y, Double z, String name) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.name = name;
    }

    public Long getX() { return x; }
    public Double getY() { return y; }
    public Double getZ() { return z; }
    public String getName() { return name; }

    public String toCsvString() {
        return String.format("%d,%f,%f,%s", x, y, z, name);
    }

    @Override
    public String toString() {
        return String.format("Location{x=%d, y=%f, z=%f, name='%s'}", x, y, z, name);
    }
}