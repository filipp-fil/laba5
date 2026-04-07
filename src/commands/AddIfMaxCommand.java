package commands;

import product.Product;
import product.ConsoleApplication;
import product.ProductReader;
import java.util.Scanner;

/**
 * Команда для добавления продукта, если он больше максимального.
 * Сравнение происходит по manufactureCost.
 */
public class AddIfMaxCommand implements Command {
    private final ConsoleApplication app;
    private final ProductReader productReader;

    /**
     * Конструктор команды add_if_max.
     * @param app консольное приложение
     * @param productReader ридер для чтения продукта
     */
    public AddIfMaxCommand(ConsoleApplication app, ProductReader productReader) {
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

        Product max = app.getCollectionManager().findMax();

        if (newProduct.compareTo(max) > 0) {
            app.getCollectionManager().addProduct(newProduct);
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