package product;

public class Organization {
    private int id;
    private String name;
    private Float annualTurnover;
    private OrganizationType type;
    private Address postalAddress;

    private static int nextId = 1;

    public Organization(String name, Float annualTurnover, OrganizationType type, Address postalAddress) {
        this.id = nextId++;
        this.name = name;
        this.annualTurnover = annualTurnover;
        this.type = type;
        this.postalAddress = postalAddress;
    }

    public Organization(int id, String name, Float annualTurnover, OrganizationType type, Address postalAddress) {
        this.id = id;
        this.name = name;
        this.annualTurnover = annualTurnover;
        this.type = type;
        this.postalAddress = postalAddress;
        if (id >= nextId) nextId = id + 1;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public Float getAnnualTurnover() { return annualTurnover; }
    public OrganizationType getType() { return type; }
    public Address getPostalAddress() { return postalAddress; }

    public String toCsvString() {
        return String.format("%d,%s,%f,%s,%s",
                id, name, annualTurnover, type.name(), postalAddress.toCsvString());
    }

    @Override
    public String toString() {
        return String.format("Organization{id=%d, name='%s', turnover=%.2f, type=%s}",
                id, name, annualTurnover, type);
    }
}