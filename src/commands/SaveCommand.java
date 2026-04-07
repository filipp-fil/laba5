package commands;

import product.ConsoleApplication;
import java.util.Scanner;

/**
 * Команда для сохранения коллекции в файл.
 */
public class SaveCommand implements Command {
    private final ConsoleApplication app;

    public SaveCommand(ConsoleApplication app) {
        this.app = app;
    }

    @Override
    public void execute(Scanner scanner, String[] args) {
        app.saveCollection();
    }

    @Override
    public String getDescription() {
        return "сохранить коллекцию в файл";
    }

    @Override
    public String getName() {
        return "save";
    }
}