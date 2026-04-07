package commands;

import product.*;
import java.util.Scanner;

/**
 * Команда для добавления нового продукта в коллекцию.
 * Поддерживает два режима:
 * 1. Интерактивный режим (без аргументов)
 * 2. Режим из строки: add {name='...', price=..., ...}
 */
public class AddCommand implements Command {
    private final ConsoleApplication app;
    private final ProductReader productReader;

    /**
     * Конструктор команды add.
     * @param app консольное приложение
     * @param productReader ридер для чтения продукта
     */
    public AddCommand(ConsoleApplication app, ProductReader productReader) {
        this.app = app;
        this.productReader = productReader;
    }

    @Override
    public void execute(Scanner scanner, String[] args) {
        try {
            Product product;

            // Если есть аргументы - пробуем парсить как строковое представление
            if (args.length > 0) {
                String productStr = String.join(" ", args);
                product = parseProductFromString(productStr);
                if (product == null) {
                    System.err.println("Ошибка парсинга продукта из строки");
                    System.out.println("Используйте формат: add {name='название', price=100, cost=50.0, uom=KILOGRAMS, manufacturer=OrgName, ...}");
                    return;
                }
            } else {
                // Интерактивный режим
                product = productReader.readProduct(scanner);
            }

            app.getCollectionManager().addProduct(product);
            System.out.println("Продукт добавлен! ID: " + product.getId());

        } catch (Exception e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
    }

    /**
     * Парсит продукт из строкового представления.
     * Формат: {name='Название', price=100, cost=50.0, uom=KILOGRAMS, manufacturer=OrgName}
     * Обязательные поля: name, price, cost, manufacturer
     * Необязательные: uom (может быть null)
     *
     * @param input строка с данными продукта
     * @return созданный продукт или null при ошибке
     */
    private Product parseProductFromString(String input) {
        try {
            // Удаляем фигурные скобки
            String content = input.trim();
            if (content.startsWith("{") && content.endsWith("}")) {
                content = content.substring(1, content.length() - 1);
            }

            // Парсим параметры
            String name = null;
            Integer price = null;
            Float cost = null;
            UnitOfMeasure uom = null;
            String manufacturerName = null;
            Float manufacturerTurnover = null;
            OrganizationType manufacturerType = null;
            String street = null;
            Long locationX = null;
            Double locationY = null;
            Double locationZ = null;
            String locationName = null;

            // Простой парсер для формата key='value' или key=value
            String[] pairs = content.split(",(?=(?:[^']*'[^']*')*[^']*$)");
            for (String pair : pairs) {
                String[] kv = pair.split("=", 2);
                if (kv.length < 2) continue;
                String key = kv[0].trim().toLowerCase();
                String value = kv[1].trim();

                // Удаляем кавычки если есть
                if (value.startsWith("'") && value.endsWith("'")) {
                    value = value.substring(1, value.length() - 1);
                }

                switch (key) {
                    case "name":
                        name = value;
                        break;
                    case "price":
                        price = Integer.parseInt(value);
                        break;
                    case "cost":
                        cost = Float.parseFloat(value);
                        break;
                    case "uom":
                        if (!value.isEmpty() && !"null".equals(value)) {
                            uom = UnitOfMeasure.valueOf(value.toUpperCase());
                        }
                        break;
                    case "manufacturer":
                        manufacturerName = value;
                        break;
                    case "manufacturer_turnover":
                        manufacturerTurnover = Float.parseFloat(value);
                        break;
                    case "manufacturer_type":
                        manufacturerType = OrganizationType.valueOf(value.toUpperCase());
                        break;
                    case "street":
                        street = value;
                        break;
                    case "location_x":
                        locationX = Long.parseLong(value);
                        break;
                    case "location_y":
                        locationY = Double.parseDouble(value);
                        break;
                    case "location_z":
                        locationZ = Double.parseDouble(value);
                        break;
                    case "location_name":
                        locationName = value;
                        break;
                }
            }

            // Валидация обязательных полей
            if (name == null || price == null || cost == null || manufacturerName == null) {
                System.err.println("Обязательные поля: name, price, cost, manufacturer");
                return null;
            }

            // Создаём координаты (можно задать дефолтные или через аргументы)
            Coordinates coordinates = new Coordinates(0.0f, 0.0);

            // Создаём производителя с дефолтными значениями, если не указаны
            if (manufacturerTurnover == null) manufacturerTurnover = 1.0f;
            if (manufacturerType == null) manufacturerType = OrganizationType.COMMERCIAL;
            if (street == null) street = "Default Street";
            if (locationX == null) locationX = 0L;
            if (locationY == null) locationY = 0.0;
            if (locationZ == null) locationZ = 0.0;
            if (locationName == null) locationName = "Default City";

            Location location = new Location(locationX, locationY, locationZ, locationName);
            Address address = new Address(street, location);
            Organization manufacturer = new Organization(manufacturerName, manufacturerTurnover, manufacturerType, address);

            return new Product(name, coordinates, price, cost, uom, manufacturer);

        } catch (Exception e) {
            System.err.println("Ошибка парсинга: " + e.getMessage());
            return null;
        }
    }

    @Override
    public String getDescription() {
        return "добавить новый продукт (интерактивно или строкой: add {name='...', price=...})";
    }

    @Override
    public String getName() {
        return "add";
    }
}