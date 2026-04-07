package commands;

import product.ConsoleApplication;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

/**
 * Команда для выполнения скрипта из файла.
 * Содержит защиту от рекурсивных вызовов (зацикливания).
 */
public class ExecuteScriptCommand implements Command {
    private final ConsoleApplication app;

    /**
     * Множество имён файлов, которые currently выполняются.
     * Используется для предотвращения рекурсии.
     */
    private static final Set<String> executingScripts = new HashSet<>();

    /**
     * Конструктор команды execute_script.
     * @param app консольное приложение
     */
    public ExecuteScriptCommand(ConsoleApplication app) {
        this.app = app;
    }

    @Override
    public void execute(Scanner scanner, String[] args) {
        if (args.length == 0) {
            System.err.println("Укажите имя файла скрипта");
            return;
        }

        String fileName = args[0];

        // Проверка на рекурсию
        if (executingScripts.contains(fileName)) {
            System.err.println("Ошибка: обнаружена рекурсия! Скрипт '" + fileName + "' уже выполняется.");
            System.err.println("Прерывание выполнения во избежание зацикливания.");
            return;
        }

        File scriptFile = new File(fileName);
        if (!scriptFile.exists()) {
            System.err.println("Файл не найден: " + fileName);
            return;
        }

        if (!scriptFile.canRead()) {
            System.err.println("Нет прав на чтение файла: " + fileName);
            return;
        }

        // Добавляем файл в список выполняющихся
        executingScripts.add(fileName);

        try (Scanner fileScanner = new Scanner(scriptFile)) {
            int lineNum = 0;
            while (fileScanner.hasNextLine()) {
                lineNum++;
                String line = fileScanner.nextLine().trim();
                if (!line.isEmpty() && !line.startsWith("#")) {
                    System.out.println("[" + fileName + ":" + lineNum + "] > " + line);

                    // Проверка на рекурсивный вызов execute_script внутри скрипта
                    if (line.toLowerCase().startsWith("execute_script")) {
                        String[] scriptArgs = line.split("\\s+", 2);
                        if (scriptArgs.length > 1 && executingScripts.contains(scriptArgs[1])) {
                            System.err.println("[" + fileName + ":" + lineNum + "] Ошибка: рекурсивный вызов скрипта '" + scriptArgs[1] + "' запрещён!");
                            continue;
                        }
                    }

                    app.getCommandManager().executeCommand(line, fileScanner);
                }
            }
            System.out.println("Скрипт '" + fileName + "' успешно выполнен (строк: " + lineNum + ")");
        } catch (FileNotFoundException e) {
            System.err.println("Файл не найден: " + fileName);
        } finally {
            // Удаляем файл из списка выполняющихся
            executingScripts.remove(fileName);
        }
    }

    @Override
    public String getDescription() {
        return "выполнить скрипт из файла (с защитой от рекурсии)";
    }

    @Override
    public String getName() {
        return "execute_script";
    }
}