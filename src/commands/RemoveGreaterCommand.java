package commands;

import product.Product;
import product.ProductApp;
import product.ProductReader;
import java.util.Iterator;
import java.util.Scanner;

public class RemoveGreaterCommand implements Command {
    private final ProductApp app;
    private final ProductReader productReader;

    public RemoveGreaterCommand(ProductApp app, ProductReader productReader) {
        this.app = app;
        this.productReader = productReader;
    }

    @Override
    public void execute(Scanner scanner, String[] args) {
        Product compareProduct = productReader.readProduct(scanner);

        int removed = 0;
        Iterator<Product> iterator = app.getCollection().iterator();
        while (iterator.hasNext()) {
            Product p = iterator.next();
            if (p.compareTo(compareProduct) > 0) {
                iterator.remove();
                removed++;
            }
        }

        System.out.println("Удалено элементов: " + removed);
    }

    @Override
    public String getDescription() {
        return "удалить все элементы, больше заданного";
    }

    @Override
    public String getName() {
        return "remove_greater";
    }
}
