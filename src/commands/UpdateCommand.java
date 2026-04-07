package commands;

import product.Product;
import product.ConsoleApplication;
import product.ProductReader;
import java.util.Scanner;

/**
 * Команда для обновления продукта по ID.
 * При обновлении сохраняет оригинальный ID продукта.
 */
public class UpdateCommand implements Command {
    private final ConsoleApplication app;
    private final ProductReader productReader;

    /**
     * Конструктор команды update.
     * @param app консольное приложение
     * @param productReader ридер для чтения продукта
     */
    public UpdateCommand(ConsoleApplication app, ProductReader productReader) {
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

            Product oldProduct = app.getCollectionManager().findById(id);

            if (oldProduct == null) {
                System.out.println("Продукт с ID " + id + " не найден");
                return;
            }

            System.out.println("Введите новые данные для продукта (ID будет сохранён):");
            Product newProduct = productReader.readProduct(scanner);

            // Сохраняем оригинальный ID
            newProduct.setId(id);

            // Удаляем старый и добавляем обновлённый
            app.getCollectionManager().removeProduct(oldProduct);
            app.getCollectionManager().addProduct(newProduct);

            System.out.println("Продукт с ID " + id + " успешно обновлён");

        } catch (NumberFormatException e) {
            System.err.println("Неверный формат ID");
        }
    }

    @Override
    public String getDescription() {
        return "обновить продукт по ID (сохраняет ID)";
    }

    @Override
    public String getName() {
        return "update";
    }
}