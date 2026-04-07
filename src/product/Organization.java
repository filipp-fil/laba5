package product;

import java.util.Locale;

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
        updateNextId(id);
    }

    private static void updateNextId(int id) {
        if (id >= nextId) {
            nextId = id + 1;
        }
    }

    public static void syncNextId(java.util.Collection<Organization> organizations) {
        int maxId = 0;
        for (Organization org : organizations) {
            if (org.getId() > maxId) {
                maxId = org.getId();
            }
        }
        if (maxId >= nextId) {
            nextId = maxId + 1;
        }
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public Float getAnnualTurnover() { return annualTurnover; }
    public OrganizationType getType() { return type; }
    public Address getPostalAddress() { return postalAddress; }

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setAnnualTurnover(Float annualTurnover) { this.annualTurnover = annualTurnover; }
    public void setType(OrganizationType type) { this.type = type; }
    public void setPostalAddress(Address postalAddress) { this.postalAddress = postalAddress; }

    /**
     * Преобразует организацию в CSV строку.
     * Использует точку как десятичный разделитель.
     */
    public String toCsvString() {
        return String.format(Locale.US, "%d,%s,%f,%s,%s",
                id,
                name,
                annualTurnover,
                type.name(),
                postalAddress.toCsvString());
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Organization{id=%d, name='%s', turnover=%.2f, type=%s}",
                id, name, annualTurnover, type);
    }
}