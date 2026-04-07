package product;

public class Address {
    private String street;
    private Location town;

    public Address(String street, Location town) {
        this.street = street;
        this.town = town;
    }

    public String getStreet() { return street; }
    public Location getTown() { return town; }

    public void setStreet(String street) { this.street = street; }
    public void setTown(Location town) { this.town = town; }

    /**
     * Преобразует адрес в CSV строку (5 полей).
     * Формат: street,locX,locY,locZ,locName
     */
    public String toCsvString() {
        return String.format("%s,%s", street, town.toCsvString());
    }

    @Override
    public String toString() {
        return String.format("Address{street='%s', town=%s}", street, town);
    }
}