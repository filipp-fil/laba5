package commands;

import product.ProductApp;
import java.util.Scanner;

public class InfoCommand implements Command {
    private final ProductApp app;

    public InfoCommand(ProductApp app) {
        this.app = app;
    }

    @Override
    public void execute(Scanner scanner, String[] args) {
        System.out.println("Тип коллекции: LinkedHashSet");
        System.out.println("Дата инициализации: " + app.getInitDate());
        System.out.println("Количество элементов: " + app.getCollection().size());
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