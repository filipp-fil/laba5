package product;

import commands.CommandFactory;
import commands.CommandRegistry;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.LinkedHashSet;
import java.util.Scanner;

public class ConsoleApplication {
    private final String fileName;
    private CollectionManager collectionManager;
    private FileManager fileManager;
    private final LocalDateTime initDate;
    private boolean running;
    private CommandManager commandManager;
    private final ProductReader productReader;

    public ConsoleApplication(String fileName) {
        this.fileName = fileName;
        this.initDate = LocalDateTime.now();
        this.running = true;
        this.productReader = new ProductReader();

        initializeComponents();
        loadCollection();
        initializeCommands();
    }

    private void initializeComponents() {
        this.fileManager = new FileManager(fileName);
    }

    private void initializeCommands() {
        CommandFactory commandFactory = new CommandFactory(this, productReader);
        CommandRegistry registry = commandFactory.getRegistry();
        this.commandManager = new CommandManager(registry, this);
    }

    private void loadCollection() {
        System.out.println("\n=== ЗАГРУЗКА КОЛЛЕКЦИИ ===");
        System.out.println("Имя файла: " + fileName);

        try {
            LinkedHashSet<Product> loaded = fileManager.loadFromFile();
            System.out.println("Загружено продуктов из файла: " + loaded.size());

            collectionManager = new CollectionManager(loaded);
            System.out.println("Коллекция инициализирована. Элементов: " + collectionManager.size());

            // Выводим содержимое для проверки
            if (!collectionManager.isEmpty()) {
                System.out.println("\nСодержимое коллекции после загрузки:");
                for (Product p : collectionManager.getCollection()) {
                    System.out.println("  - ID: " + p.getId() + ", Name: " + p.getName() +
                            ", Price: " + p.getPrice());
                }
            } else {
                System.out.println("Коллекция пуста!");
            }

        } catch (IOException e) {
            System.err.println("Ошибка загрузки: " + e.getMessage());
            collectionManager = new CollectionManager();
        }

        System.out.println("=== КОНЕЦ ЗАГРУЗКИ ===\n");
    }

    public void run() {
        Scanner scanner = new Scanner(System.in);
        printWelcomeMessage();

        while (running) {
            System.out.print("\n> ");
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) continue;
            commandManager.executeCommand(input, scanner);
        }

        scanner.close();
    }

    private void printWelcomeMessage() {
        System.out.println("=== Управление коллекцией продуктов ===");
        System.out.println("Файл коллекции: " + fileName);
        System.out.println("Введите 'help' для списка команд");
    }

    public void saveCollection() {
        try {
            System.out.println("\n=== СОХРАНЕНИЕ КОЛЛЕКЦИИ ===");
            System.out.println("Продуктов в коллекции: " + collectionManager.size());
            fileManager.saveToFile(collectionManager.getCollection());
            System.out.println("=== КОНЕЦ СОХРАНЕНИЯ ===\n");
        } catch (IOException e) {
            System.err.println("Ошибка сохранения: " + e.getMessage());
        }
    }

    public void stop() {
        System.out.println("До свидания!");
        this.running = false;
    }

    public CollectionManager getCollectionManager() {
        return collectionManager;
    }

    public LocalDateTime getInitDate() {
        return initDate;
    }

    public CommandManager getCommandManager() {
        return commandManager;
    }
}