package commands;

import product.Product;
import product.ConsoleApplication;
import java.util.Scanner;

/**
 * Команда для фильтрации продуктов по имени производителя.
 * Выводит все продукты, у которых имя производителя содержит указанную подстроку.
 */
public class FilterByManufacturerCommand implements Command {
    private final ConsoleApplication app;

    /**
     * Конструктор команды filter_by_manufacturer.
     * @param app консольное приложение
     */
    public FilterByManufacturerCommand(ConsoleApplication app) {
        this.app = app;
    }

    @Override
    public void execute(Scanner scanner, String[] args) {
        if (args.length == 0) {
            System.err.println("Укажите имя производителя");
            return;
        }

        String name = args[0];
        boolean found = false;

        for (Product p : app.getCollectionManager().getCollection()) {
            if (p.getManufacturer().getName().toLowerCase().contains(name.toLowerCase())) {
                System.out.println(p);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Продукты не найдены");
        }
    }

    @Override
    public String getDescription() {
        return "фильтр по производителю";
    }

    @Override
    public String getName() {
        return "filter_by_manufacturer";
    }
}