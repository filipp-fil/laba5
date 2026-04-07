package product;

import java.util.Scanner;

public class ProductReader {

    public Product readProduct(Scanner scanner) {
        System.out.println("\n=== Создание нового продукта ===");

        String name = readName(scanner);
        Coordinates coordinates = readCoordinates(scanner);
        Integer price = readPrice(scanner);
        Float cost = readCost(scanner);
        UnitOfMeasure uom = readUnitOfMeasure(scanner);
        Organization organization = readOrganization(scanner);

        return new Product(name, coordinates, price, cost, uom, organization);
    }

    private String readName(Scanner scanner) {
        while (true) {
            System.out.print("Название продукта: ");
            String name = scanner.nextLine().trim();
            if (!name.isEmpty()) return name;
            System.out.println("Имя не может быть пустым!");
        }
    }

    private Coordinates readCoordinates(Scanner scanner) {
        System.out.println("Координаты:");

        float x;
        while (true) {
            System.out.print("  X: ");
            try {
                x = Float.parseFloat(scanner.nextLine());
                break;
            } catch (NumberFormatException e) {
                System.out.println("Введите число!");
            }
        }

        double y;
        while (true) {
            System.out.print("  Y: ");
            try {
                y = Double.parseDouble(scanner.nextLine());
                break;
            } catch (NumberFormatException e) {
                System.out.println("Введите число!");
            }
        }

        return new Coordinates(x, y);
    }

    private Integer readPrice(Scanner scanner) {
        while (true) {
            System.out.print("Цена (>0): ");
            try {
                int price = Integer.parseInt(scanner.nextLine());
                if (price > 0) return price;
                System.out.println("Цена должна быть > 0!");
            } catch (NumberFormatException e) {
                System.out.println("Введите целое число!");
            }
        }
    }

    private Float readCost(Scanner scanner) {
        while (true) {
            System.out.print("Стоимость производства: ");
            try {
                return Float.parseFloat(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Введите число!");
            }
        }
    }

    private UnitOfMeasure readUnitOfMeasure(Scanner scanner) {
        while (true) {
            System.out.println("Единица измерения (" + UnitOfMeasure.getNames() + "):");
            System.out.print("  (оставьте пустым, если неизвестно): ");
            String uomStr = scanner.nextLine().trim();

            if (uomStr.isEmpty()) {
                return null; // Пользователь не ввёл значение
            }

            try {
                return UnitOfMeasure.valueOf(uomStr); // Пытаемся найти в enum
            } catch (IllegalArgumentException e) {
                System.out.println("Такой единицы измерения нет. Попробуйте другой вариант.");
            }
        }
    }

    private Organization readOrganization(Scanner scanner) {
        System.out.println("Производитель:");

        String name = readOrganizationName(scanner);
        Float turnover = readTurnover(scanner);
        OrganizationType type = readOrganizationType(scanner);
        Address address = readAddress(scanner);

        return new Organization(name, turnover, type, address);
    }

    private String readOrganizationName(Scanner scanner) {
        while (true) {
            System.out.print("  Название: ");
            String name = scanner.nextLine().trim();
            if (!name.isEmpty()) return name;
            System.out.println("Название не может быть пустым!");
        }
    }

    private Float readTurnover(Scanner scanner) {
        while (true) {
            System.out.print("  Годовой оборот (>0): ");
            try {
                float turnover = Float.parseFloat(scanner.nextLine());
                if (turnover > 0) return turnover;
                System.out.println("Оборот должен быть > 0!");
            } catch (NumberFormatException e) {
                System.out.println("Введите число!");
            }
        }
    }

    private OrganizationType readOrganizationType(Scanner scanner) {
        System.out.println("  Тип организации (доступны: " + OrganizationType.getNames() + "):");
        while (true) {
            System.out.print("  Тип: ");
            String typeStr = scanner.nextLine().trim().toUpperCase();
            try {
                return OrganizationType.valueOf(typeStr);
            } catch (IllegalArgumentException e) {
                System.out.println("  Неверный тип! Доступны: " + OrganizationType.getNames());
            }
        }
    }

    private Address readAddress(Scanner scanner) {
        System.out.println("\n  === АДРЕС ОРГАНИЗАЦИИ ===");

        String street = readStreet(scanner);
        Location town = readLocation(scanner);

        return new Address(street, town);
    }

    private String readStreet(Scanner scanner) {
        while (true) {
            System.out.print("  Улица (не более 184 символов): ");
            String street = scanner.nextLine().trim();

            if (street.isEmpty()) {
                System.out.println("    Ошибка: улица не может быть пустой!");
                continue;
            }

            if (street.length() > 184) {
                System.out.println("    Ошибка: улица слишком длинная! Максимум 184 символа.");
                System.out.println("    Текущая длина: " + street.length() + " символов");
                continue;
            }

            return street;
        }
    }

    private Location readLocation(Scanner scanner) {
        System.out.println("\n  === МЕСТОПОЛОЖЕНИЕ (ГОРОД) ===");

        long x = readLocationX(scanner);
        Double y = readLocationY(scanner);
        Double z = readLocationZ(scanner);
        String name = readLocationName(scanner);

        return new Location(x, y, z, name);
    }

    private long readLocationX(Scanner scanner) {
        while (true) {
            System.out.print("    X координата (целое число): ");
            try {
                return Long.parseLong(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("    Ошибка: введите целое число!");
            }
        }
    }

    private Double readLocationY(Scanner scanner) {
        while (true) {
            System.out.print("    Y координата (дробное число): ");
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("    Ошибка: введите число (например, 55.5)!");
            }
        }
    }

    private Double readLocationZ(Scanner scanner) {
        while (true) {
            System.out.print("    Z координата (дробное число): ");
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("    Ошибка: введите число (например, 150.0)!");
            }
        }
    }

    private String readLocationName(Scanner scanner) {
        while (true) {
            System.out.print("    Название города: ");
            String name = scanner.nextLine().trim();
            if (!name.isEmpty()) return name;
            System.out.println("    Ошибка: название города не может быть пустым!");
        }
    }
}
