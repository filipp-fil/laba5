package commands;

import product.Product;
import product.ConsoleApplication;
import product.ProductReader;
import java.util.Scanner;

/**
 * Команда для добавления продукта, если он меньше минимального.
 * Сравнение происходит по manufactureCost.
 */
public class AddIfMinCommand implements Command {
    private final ConsoleApplication app;
    private final ProductReader productReader;

    /**
     * Конструктор команды add_if_min.
     * @param app консольное приложение
     * @param productReader ридер для чтения продукта
     */
    public AddIfMinCommand(ConsoleApplication app, ProductReader productReader) {
        this.app = app;
        this.productReader = productReader;
    }

    @Override
    public void execute(Scanner scanner, String[] args) {
        Product newProduct = productReader.readProduct(scanner);

        if (app.getCollectionManager().isEmpty()) {
            app.getCollectionManager().addProduct(newProduct);
            System.out.println("Добавлен (коллекция была пуста)");
            return;
        }

        Product min = app.getCollectionManager().findMin();

        if (newProduct.compareTo(min) < 0) {
            app.getCollectionManager().addProduct(newProduct);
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