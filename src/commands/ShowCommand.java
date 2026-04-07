package commands;

import product.Product;
import product.ConsoleApplication;
import java.util.Scanner;

/**
 * Команда для отображения всех продуктов в коллекции.
 */
public class ShowCommand implements Command {
    private final ConsoleApplication app;

    /**
     * Конструктор команды show.
     * @param app консольное приложение
     */
    public ShowCommand(ConsoleApplication app) {
        this.app = app;
    }

    @Override
    public void execute(Scanner scanner, String[] args) {
        if (app.getCollectionManager().isEmpty()) {
            System.out.println("Коллекция пуста");
            return;
        }
        System.out.println("\n=== Все продукты ===");
        for (Product p : app.getCollectionManager().getCollection()) {
            System.out.println(p);
        }
    }

    @Override
    public String getDescription() {
        return "показать все продукты";
    }

    @Override
    public String getName() {
        return "show";
    }
}