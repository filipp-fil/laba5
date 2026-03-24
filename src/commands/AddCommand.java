package commands;

import product.Product;
import product.ProductApp;
import product.ProductReader;
import java.util.Scanner;

public class AddCommand implements Command {
    private final ProductApp app;
    private final ProductReader productReader;

    public AddCommand(ProductApp app, ProductReader productReader) {
        this.app = app;
        this.productReader = productReader;
    }

    @Override
    public void execute(Scanner scanner, String[] args) {
        try {
            Product product = productReader.readProduct(scanner);
            app.getCollection().add(product);
            System.out.println("Продукт добавлен! ID: " + product.getId());
        } catch (Exception e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
    }

    @Override
    public String getDescription() {
        return "добавить новый продукт";
    }

    @Override
    public String getName() {
        return "add";
    }
}