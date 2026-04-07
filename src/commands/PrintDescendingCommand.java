package commands;

import product.Product;
import product.ConsoleApplication;
import java.util.*;

/**
 * Команда для вывода всех продуктов в порядке убывания.
 * Сортировка происходит по manufactureCost.
 */
public class PrintDescendingCommand implements Command {
    private final ConsoleApplication app;

    /**
     * Конструктор команды print_descending.
     * @param app консольное приложение
     */
    public PrintDescendingCommand(ConsoleApplication app) {
        this.app = app;
    }

    @Override
    public void execute(Scanner scanner, String[] args) {
        List<Product> list = new ArrayList<>(app.getCollectionManager().getCollection());
        list.sort(Collections.reverseOrder());

        if (list.isEmpty()) {
            System.out.println("Коллекция пуста");
            return;
        }

        for (Product p : list) {
            System.out.println(p);
        }
    }

    @Override
    public String getDescription() {
        return "вывести в обратном порядке";
    }

    @Override
    public String getName() {
        return "print_descending";
    }
}