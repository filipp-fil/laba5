package commands;

import product.ProductApp;
import java.io.IOException;
import java.util.Scanner;

public class SaveCommand implements Command {
    private final ProductApp app;

    public SaveCommand(ProductApp app) {
        this.app = app;
    }

    @Override
    public void execute(Scanner scanner, String[] args) {
        try {
            app.getFileManager().saveToFile(app.getCollection());
            System.out.println("Сохранено!");
        } catch (IOException e) {
            System.err.println("Ошибка сохранения: " + e.getMessage());
        }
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
