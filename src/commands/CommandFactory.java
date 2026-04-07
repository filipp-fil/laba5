package commands;

import product.ConsoleApplication;
import product.ProductReader;

/**
 * Фабрика для создания и регистрации всех команд.
 */
public class CommandFactory {
    private final ConsoleApplication app;
    private final ProductReader productReader;
    private final CommandRegistry registry;

    public CommandFactory(ConsoleApplication app, ProductReader productReader) {
        this.app = app;
        this.productReader = productReader;
        this.registry = new CommandRegistry();
        initializeCommands();
    }

    private void initializeCommands() {
        registry.register(new HelpCommand(registry));
        registry.register(new InfoCommand(app));
        registry.register(new ShowCommand(app));
        registry.register(new AddCommand(app, productReader));
        registry.register(new UpdateCommand(app, productReader));
        registry.register(new RemoveByIdCommand(app));
        registry.register(new ClearCommand(app));
        registry.register(new SaveCommand(app));
        registry.register(new ExecuteScriptCommand(app));
        registry.register(new ExitCommand(app));
        registry.register(new AddIfMaxCommand(app, productReader));
        registry.register(new AddIfMinCommand(app, productReader));
        registry.register(new RemoveGreaterCommand(app, productReader));
        registry.register(new FilterByManufacturerCommand(app));
        registry.register(new PrintDescendingCommand(app));
        registry.register(new PrintUniqueCostCommand(app));
    }

    public CommandRegistry getRegistry() {
        return registry;
    }
}