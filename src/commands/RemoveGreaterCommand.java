package commands;

import product.Product;
import product.ConsoleApplication;
import product.ProductReader;
import java.util.Scanner;

/**
 * Команда для удаления всех продуктов, которые больше заданного.
 * Сравнение происходит по manufactureCost.
 */
public class RemoveGreaterCommand implements Command {
    private final ConsoleApplication app;
    private final ProductReader productReader;

    /**
     * Конструктор команды remove_greater.
     * @param app консольное приложение
     * @param productReader ридер для чтения продукта
     */
    public RemoveGreaterCommand(ConsoleApplication app, ProductReader productReader) {
        this.app = app;
        this.productReader = productReader;
    }

    @Override
    public void execute(Scanner scanner, String[] args) {
        Product compareProduct = productReader.readProduct(scanner);
        int removed = app.getCollectionManager().removeGreater(compareProduct);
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