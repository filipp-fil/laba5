package commands;

import product.Product;
import product.ProductApp;
import product.ProductReader;
import java.util.Scanner;

public class AddIfMaxCommand implements Command {
    private final ProductApp app;
    private final ProductReader productReader;

    public AddIfMaxCommand(ProductApp app, ProductReader productReader) {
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

        Product max = null;
        for (Product p : app.getCollection()) {
            if (max == null || p.compareTo(max) > 0) {
                max = p;
            }
        }

        if (newProduct.compareTo(max) > 0) {
            app.getCollection().add(newProduct);
            System.out.println("Добавлен (больше максимального)");
        } else {
            System.out.println("Не добавлен (не больше максимального)");
        }
    }

    @Override
    public String getDescription() {
        return "добавить, если больше максимального";
    }

    @Override
    public String getName() {
        return "add_if_max";
    }
}