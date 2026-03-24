package commands;

import product.Product;
import product.ProductApp;
import java.util.*;

public class PrintDescendingCommand implements Command {
    private final ProductApp app;

    public PrintDescendingCommand(ProductApp app) {
        this.app = app;
    }

    @Override
    public void execute(Scanner scanner, String[] args) {
        List<Product> list = new ArrayList<>(app.getCollection());
        list.sort(Collections.reverseOrder());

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
