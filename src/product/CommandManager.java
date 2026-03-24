package product;

import commands.Command;
import commands.CommandRegistry;
import java.util.Scanner;

public class CommandManager {
    private final CommandRegistry registry;
    private final ProductApp app;

    public CommandManager(CommandRegistry registry, ProductApp app) {
        this.registry = registry;
        this.app = app;
    }

    public void executeCommand(String input, Scanner scanner) {
        String[] parts = input.split(" ", 2);
        String commandName = parts[0].toLowerCase();
        String[] args = parts.length > 1 ? parts[1].split(" ") : new String[0];

        Command command = registry.get(commandName);
        if (command != null) {
            try {
                command.execute(scanner, args);
            } catch (Exception e) {
                System.err.println("Ошибка выполнения команды: " + e.getMessage());
                e.printStackTrace();
            }
        } else {
            System.out.println("Неизвестная команда. Введите 'help'");
        }
    }

    public void printHelp() {
        registry.printHelp();
    }

    public ProductApp getApp() {
        return app;
    }
}