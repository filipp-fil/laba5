package commands;

import java.util.*;

public class CommandRegistry {
    private final Map<String, Command> commands = new LinkedHashMap<>();

    public void register(Command command) {
        commands.put(command.getName(), command);
    }

    public Command get(String name) {
        return commands.get(name.toLowerCase());
    }

    public Collection<Command> getAll() {
        return commands.values();
    }

    public boolean contains(String name) {
        return commands.containsKey(name.toLowerCase());
    }

    public void printHelp() {
        System.out.println("\nДоступные команды:");
        for (Command command : commands.values()) {
            System.out.printf("  %-25s - %s%n", command.getName(), command.getDescription());
        }
    }
}
