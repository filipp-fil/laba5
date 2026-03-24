package commands;

import product.Product;
import product.ProductApp;
import product.ProductReader;
import java.util.Scanner;

public class UpdateCommand implements Command {
    private final ProductApp app;
    private final ProductReader productReader;

    public UpdateCommand(ProductApp app, ProductReader productReader) {
        this.app = app;
        this.productReader = productReader;
    }

    @Override
    public void execute(Scanner scanner, String[] args) {
        if (args.length == 0) {
            System.err.println("Укажите ID продукта");
            return;
        }

        try {
            long id = Long.parseLong(args[0]);

            Product oldProduct = null;
            for (Product p : app.getCollection()) {
                if (p.getId() == id) {
                    oldProduct = p;
                    break;
                }
            }

            if (oldProduct == null) {
                System.out.println("Продукт с ID " + id + " не найден");
                return;
            }

            app.getCollection().remove(oldProduct);
            System.out.println("Введите новые данные для продукта:");
            Product newProduct = productReader.readProduct(scanner);
            app.getCollection().add(newProduct);
            System.out.println("Продукт обновлён. Новый ID: " + newProduct.getId());

        } catch (NumberFormatException e) {
            System.err.println("Неверный формат ID");
        }
    }

    @Override
    public String getDescription() {
        return "обновить продукт по ID";
    }

    @Override
    public String getName() {
        return "update";
    }
}
