package product;

public enum UnitOfMeasure {
    KILOGRAMS,
    METERS,
    LITERS,
    MILLILITERS;

    public static String getNames() {
        StringBuilder sb = new StringBuilder();
        for (UnitOfMeasure uom : values()) {
            if (sb.length() > 0) sb.append(", ");
            sb.append(uom.name());
        }
        return sb.toString();
    }
}