package commands;

import product.Product;
import product.ProductApp;
import java.util.*;

public class PrintUniqueCostCommand implements Command {
    private final ProductApp app;

    public PrintUniqueCostCommand(ProductApp app) {
        this.app = app;
    }

    @Override
    public void execute(Scanner scanner, String[] args) {
        Set<Float> costs = new HashSet<>();
        for (Product p : app.getCollection()) {
            costs.add(p.getManufactureCost());
        }

        List<Float> sorted = new ArrayList<>(costs);
        Collections.sort(sorted);

        for (Float cost : sorted) {
            System.out.printf("%.2f%n", cost);
        }
    }

    @Override
    public String getDescription() {
        return "уникальные стоимости производства";
    }

    @Override
    public String getName() {
        return "print_unique_manufacture_cost";
    }
}
