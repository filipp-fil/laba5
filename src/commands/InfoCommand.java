package commands;

import product.ConsoleApplication;
import java.util.Scanner;

/**
 * Команда для вывода информации о коллекции.
 */
public class InfoCommand implements Command {
    private final ConsoleApplication app;

    public InfoCommand(ConsoleApplication app) {
        this.app = app;
    }

    @Override
    public void execute(Scanner scanner, String[] args) {
        System.out.println("Тип коллекции: LinkedHashSet");
        System.out.println("Дата инициализации: " + app.getInitDate());
        System.out.println("Количество элементов: " + app.getCollectionManager().size());
    }

    @Override
    public String getDescription() {
        return "информация о коллекции";
    }

    @Override
    public String getName() {
        return "info";
    }
}