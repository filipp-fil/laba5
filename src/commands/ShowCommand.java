package commands;

import product.Product;
import product.ProductApp;
import java.util.Scanner;

public class ShowCommand implements Command {
    private final ProductApp app;

    public ShowCommand(ProductApp app) {
        this.app = app;
    }

    @Override
    public void execute(Scanner scanner, String[] args) {
        if (app.getCollection().isEmpty()) {
            System.out.println("Коллекция пуста");
            return;
        }
        System.out.println("\n=== Все продукты ===");
        for (Product p : app.getCollection()) {
            System.out.println(p);
        }
    }

    @Override
    public String getDescription() {
        return "показать все продукты";
    }

    @Override
    public String getName() {
        return "show";
    }
}
