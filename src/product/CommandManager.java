package product;

import commands.Command;
import commands.CommandRegistry;
import java.util.Scanner;

/**
 * Менеджер для выполнения команд.
 */
public class CommandManager {
    private final CommandRegistry registry;
    private final ConsoleApplication app;

    /**
     * Конструктор менеджера команд.
     * @param registry реестр команд
     * @param app консольное приложение
     */
    public CommandManager(CommandRegistry registry, ConsoleApplication app) {
        this.registry = registry;
        this.app = app;
    }

    /**
     * Выполнить команду по её имени.
     * @param input пользовательский ввод
     * @param scanner сканнер для чтения данных
     */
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
            }
        } else {
            System.out.println("Неизвестная команда. Введите 'help'");
        }
    }

    /**
     * Получить консольное приложение.
     * @return экземпляр ConsoleApplication
     */
    public ConsoleApplication getApp() {
        return app;
    }
}