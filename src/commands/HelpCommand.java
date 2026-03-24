package commands;

import java.util.Scanner;

public class HelpCommand implements Command {
    private final CommandRegistry registry;

    public HelpCommand(CommandRegistry registry) {
        this.registry = registry;
    }

    @Override
    public void execute(Scanner scanner, String[] args) {
        registry.printHelp();
    }

    @Override
    public String getDescription() {
        return "показать эту справку";
    }

    @Override
    public String getName() {
        return "help";
    }
}
