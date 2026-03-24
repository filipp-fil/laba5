package commands;

import product.ProductApp;
import java.util.Scanner;

public class ExitCommand implements Command {
    private final ProductApp app;

    public ExitCommand(ProductApp app) {
        this.app = app;
    }

    @Override
    public void execute(Scanner scanner, String[] args) {
        System.out.println("До свидания!");
        app.setRunning(false);
    }

    @Override
    public String getDescription() {
        return "выйти";
    }

    @Override
    public String getName() {
        return "exit";
    }
}