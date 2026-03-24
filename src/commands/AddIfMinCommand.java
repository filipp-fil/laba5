package commands;

import product.Product;
import product.ProductApp;
import product.ProductReader;
import java.util.Scanner;

public class AddIfMinCommand implements Command {
    private final ProductApp app;
    private final ProductReader productReader;

    public AddIfMinCommand(ProductApp app, ProductReader productReader) {
        this.app = app;
        this.productReader = productReader;
    }

    @Override
    public void execute(Scanner scanner, String[] args) {
        Product newProduct = productReader.readProduct(scanner);

        if (app.getCollection().isEmpty()) {
            app.getCollection().add(newProduct);
            System.out.println("Добавлен (коллекция была пуста)");
            return;
        }

        Product min = null;
        for (Product p : app.getCollection()) {
            if (min == null || p.compareTo(min) < 0) {
                min = p;
            }
        }

        if (newProduct.compareTo(min) < 0) {
            app.getCollection().add(newProduct);
            System.out.println("Добавлен (меньше минимального)");
        } else {
            System.out.println("Не добавлен (не меньше минимального)");
        }
    }

    @Override
    public String getDescription() {
        return "добавить, если меньше минимального";
    }

    @Override
    public String getName() {
        return "add_if_min";
    }
}
