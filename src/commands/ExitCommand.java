package commands;

import product.ConsoleApplication;
import java.util.Scanner;

/**
 * Команда для выхода из приложения.
 */
public class ExitCommand implements Command {
    private final ConsoleApplication app;

    public ExitCommand(ConsoleApplication app) {
        this.app = app;
    }

    @Override
    public void execute(Scanner scanner, String[] args) {
        app.stop();
    }

    @Override
    public String getDescription() {
        return "выйти из приложения";
    }

    @Override
    public String getName() {
        return "exit";
    }
}