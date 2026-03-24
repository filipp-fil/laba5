package commands;

import product.ProductApp;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ExecuteScriptCommand implements Command {
    private final ProductApp app;

    public ExecuteScriptCommand(ProductApp app) {
        this.app = app;
    }

    @Override
    public void execute(Scanner scanner, String[] args) {
        if (args.length == 0) {
            System.err.println("Укажите имя файла скрипта");
            return;
        }

        String fileName = args[0];

        try (Scanner fileScanner = new Scanner(new File(fileName))) {
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine().trim();
                if (!line.isEmpty() && !line.startsWith("#")) {
                    System.out.println("> " + line);
                    app.getCommandManager().executeCommand(line, fileScanner);
                }
            }
            System.out.println("Скрипт выполнен");
        } catch (FileNotFoundException e) {
            System.err.println("Файл не найден: " + fileName);
        }
    }

    @Override
    public String getDescription() {
        return "выполнить скрипт из файла";
    }

    @Override
    public String getName() {
        return "execute_script";
    }
}
