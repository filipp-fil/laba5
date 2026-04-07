package commands;

import product.ConsoleApplication;
import java.util.Scanner;

/**
 * Команда для очистки коллекции.
 * Удаляет все элементы из коллекции.
 */
public class ClearCommand implements Command {
    private final ConsoleApplication app;

    /**
     * Конструктор команды clear.
     * @param app консольное приложение
     */
    public ClearCommand(ConsoleApplication app) {
        this.app = app;
    }

    @Override
    public void execute(Scanner scanner, String[] args) {
        app.getCollectionManager().clear();
        System.out.println("Коллекция очищена");
    }

    @Override
    public String getDescription() {
        return "очистить коллекцию";
    }

    @Override
    public String getName() {
        return "clear";
    }
}