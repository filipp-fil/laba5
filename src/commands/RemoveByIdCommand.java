package commands;

import product.ConsoleApplication;
import java.util.Scanner;

/**
 * Команда для удаления продукта по ID.
 */
public class RemoveByIdCommand implements Command {
    private final ConsoleApplication app;

    /**
     * Конструктор команды remove_by_id.
     * @param app консольное приложение
     */
    public RemoveByIdCommand(ConsoleApplication app) {
        this.app = app;
    }

    @Override
    public void execute(Scanner scanner, String[] args) {
        if (args.length == 0) {
            System.err.println("Укажите ID продукта");
            return;
        }

        try {
            long id = Long.parseLong(args[0]);
            boolean removed = app.getCollectionManager().removeById(id);
            if (removed) {
                System.out.println("Продукт с ID " + id + " удалён");
            } else {
                System.out.println("Продукт с ID " + id + " не найден");
            }
        } catch (NumberFormatException e) {
            System.err.println("Неверный формат ID");
        }
    }

    @Override
    public String getDescription() {
        return "удалить продукт по ID";
    }

    @Override
    public String getName() {
        return "remove_by_id";
    }
}