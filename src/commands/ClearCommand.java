package commands;

import product.ProductApp;
import java.util.Scanner;

public class ClearCommand implements Command {
    private final ProductApp app;

    public ClearCommand(ProductApp app) {
        this.app = app;
    }

    @Override
    public void execute(Scanner scanner, String[] args) {
        app.getCollection().clear();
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