package product;

import commands.CommandFactory;
import commands.CommandRegistry;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.*;

public class ProductApp {
    private LinkedHashSet<Product> collection;
    private FileManager fileManager;
    private LocalDateTime initDate;
    private boolean running;
    private CommandManager commandManager;
    private ProductReader productReader;
    
    public ProductApp(String fileName) {
        this.fileManager = new FileManager(fileName);
        this.initDate = LocalDateTime.now();
        this.running = true;
        this.productReader = new ProductReader();
        
        CommandFactory commandFactory = new CommandFactory(this, productReader);
        CommandRegistry registry = commandFactory.getRegistry();
        this.commandManager = new CommandManager(registry, this);
        
        loadCollection();
    }
    
    private void loadCollection() {
        try {
            collection = fileManager.loadFromFile();
            System.out.println("Коллекция загружена. Элементов: " + collection.size());
        } catch (IOException e) {
            System.err.println("Ошибка загрузки: " + e.getMessage());
            collection = new LinkedHashSet<>();
        }
    }
    
    public void run() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Управление коллекцией продуктов ===");
        System.out.println("Введите 'help' для списка команд");
        
        while (running) {
            System.out.print("\n> ");
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) continue;
            commandManager.executeCommand(input, scanner);
        }
        
        scanner.close();
    }
    
    public LinkedHashSet<Product> getCollection() { return collection; }
    public void setCollection(LinkedHashSet<Product> collection) { this.collection = collection; }
    public FileManager getFileManager() { return fileManager; }
    public LocalDateTime getInitDate() { return initDate; }
    public void setRunning(boolean running) { this.running = running; }
    public boolean isRunning() { return running; }
    public ProductReader getProductReader() { return productReader; }
    public CommandManager getCommandManager() { return commandManager; }
    
    public static void main(String[] args) {
        String fileName = System.getenv("PRODUCT_FILE");
        if (fileName == null || fileName.isEmpty()) {
            fileName = "products.csv";
        }
        System.out.println("Используем файл: " + fileName);
        ProductApp app = new ProductApp(fileName);
        app.run();
    }
}