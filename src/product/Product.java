package product;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Product implements Comparable<Product> {
    private static long nextId = 1;
    private long id;
    private String name;
    private Coordinates coordinates;
    private LocalDate creationDate;
    private Integer price;
    private Float manufactureCost;
    private UnitOfMeasure unitOfMeasure;
    private Organization manufacturer;

    public Product(String name, Coordinates coordinates, Integer price, Float manufactureCost,
                   UnitOfMeasure unitOfMeasure, Organization manufacturer) {
        this.id = nextId++;
        this.name = name;
        this.coordinates = coordinates;
        this.creationDate = LocalDate.now();
        this.price = price;
        this.manufactureCost = manufactureCost;
        this.unitOfMeasure = unitOfMeasure;
        this.manufacturer = manufacturer;
    }

    public Product(long id, String name, Coordinates coordinates, LocalDate creationDate,
                   Integer price, Float manufactureCost, UnitOfMeasure unitOfMeasure, Organization manufacturer) {
        this.id = id;
        this.name = name;
        this.coordinates = coordinates;
        this.creationDate = creationDate;
        this.price = price;
        this.manufactureCost = manufactureCost;
        this.unitOfMeasure = unitOfMeasure;
        this.manufacturer = manufacturer;
        if (id >= nextId) nextId = id + 1;
    }

    public long getId() { return id; }
    public String getName() { return name; }
    public Coordinates getCoordinates() { return coordinates; }
    public LocalDate getCreationDate() { return creationDate; }
    public Integer getPrice() { return price; }
    public Float getManufactureCost() { return manufactureCost; }
    public UnitOfMeasure getUnitOfMeasure() { return unitOfMeasure; }
    public Organization getManufacturer() { return manufacturer; }

    public void setId(long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setCoordinates(Coordinates coordinates) { this.coordinates = coordinates; }
    public void setPrice(Integer price) { this.price = price; }
    public void setManufactureCost(Float manufactureCost) { this.manufactureCost = manufactureCost; }
    public void setUnitOfMeasure(UnitOfMeasure unitOfMeasure) { this.unitOfMeasure = unitOfMeasure; }
    public void setManufacturer(Organization manufacturer) { this.manufacturer = manufacturer; }

    public String toCsvString() {
        return String.format("%d,%s,%s,%s,%s,%d,%f,%s,%s",
                id, name, coordinates.getX(), coordinates.getY(), creationDate,
                price, manufactureCost,
                unitOfMeasure != null ? unitOfMeasure.name() : "",
                manufacturer.toCsvString());
    }

    @Override
    public int compareTo(Product other) {
        return Float.compare(this.manufactureCost, other.manufactureCost);
    }

    @Override
    public String toString() {
        return String.format("Product{id=%d, name='%s', price=%d, cost=%.2f, uom=%s, manufacturer=%s}",
                id, name, price, manufactureCost, unitOfMeasure, manufacturer.getName());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return id == product.id;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(id);
    }
}