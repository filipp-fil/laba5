package commands;

import product.Product;
import product.ConsoleApplication;
import java.util.*;

/**
 * Команда для вывода уникальных значений manufactureCost.
 * Выводит все уникальные стоимости производства в отсортированном порядке.
 */
public class PrintUniqueCostCommand implements Command {
    private final ConsoleApplication app;

    /**
     * Конструктор команды print_unique_manufacture_cost.
     * @param app консольное приложение
     */
    public PrintUniqueCostCommand(ConsoleApplication app) {
        this.app = app;
    }

    @Override
    public void execute(Scanner scanner, String[] args) {
        Set<Float> costs = new HashSet<>();
        for (Product p : app.getCollectionManager().getCollection()) {
            costs.add(p.getManufactureCost());
        }

        List<Float> sorted = new ArrayList<>(costs);
        Collections.sort(sorted);

        if (sorted.isEmpty()) {
            System.out.println("Коллекция пуста");
            return;
        }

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