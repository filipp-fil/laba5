package product;

import java.io.*;
import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.Locale;

public class FileManager {
    private String fileName;

    public FileManager(String fileName) {
        this.fileName = fileName;
    }

    public LinkedHashSet<Product> loadFromFile() throws IOException {
        LinkedHashSet<Product> products = new LinkedHashSet<>();
        File file = new File(fileName);

        if (!file.exists()) {
            System.out.println("Файл не найден: " + fileName);
            System.out.println("Создаём новую коллекцию");
            return products;
        }

        if (!file.canRead()) {
            throw new IOException("Нет прав на чтение файла: " + fileName);
        }

        System.out.println("Чтение файла: " + fileName);

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            int lineNum = 0;
            int successCount = 0;

            while ((line = reader.readLine()) != null) {
                lineNum++;
                line = line.trim();

                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }

                System.out.println("Строка " + lineNum + ": " + line);

                try {
                    Product product = parseProduct(line);
                    if (product != null) {
                        products.add(product);
                        successCount++;
                        System.out.println("  -> Успешно загружен продукт: ID=" + product.getId());
                    }
                } catch (Exception e) {
                    System.err.println("Ошибка в строке " + lineNum + ": " + e.getMessage());
                }
            }

            System.out.println("Загружено продуктов: " + successCount + " из " + lineNum + " строк");
        }

        return products;
    }

    public void saveToFile(LinkedHashSet<Product> products) throws IOException {
        System.out.println("Сохранение в файл: " + fileName);
        System.out.println("Продуктов для сохранения: " + products.size());

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (Product product : products) {
                String line = product.toCsvString();
                writer.write(line);
                writer.newLine();
                System.out.println("  -> Сохранён: " + line);
            }
        }

        System.out.println("Сохранено продуктов: " + products.size());
    }

    public Product parseProduct(String csvLine) {
        String[] parts = csvLine.split(",");

        if (parts.length < 17) {
            throw new IllegalArgumentException("Недостаточно полей. Ожидается 17, получено " + parts.length);
        }

        try {
            // Используем Locale.US для парсинга чисел с точкой
            java.text.NumberFormat numberFormat = java.text.NumberFormat.getInstance(Locale.US);

            // Поле 0: ID продукта
            long id = Long.parseLong(parts[0].trim());

            // Поле 1: Название продукта
            String name = parts[1].trim();

            // Поле 2: X координата (Float)
            Float x = numberFormat.parse(parts[2].trim()).floatValue();

            // Поле 3: Y координата (Double)
            Double y = numberFormat.parse(parts[3].trim()).doubleValue();
            Coordinates coordinates = new Coordinates(x, y);

            // Поле 4: Дата создания
            LocalDate date = LocalDate.parse(parts[4].trim());

            // Поле 5: Цена
            Integer price = Integer.parseInt(parts[5].trim());

            // Поле 6: Стоимость производства
            Float cost = numberFormat.parse(parts[6].trim()).floatValue();

            // Поле 7: Единица измерения
            String uomStr = parts[7].trim();
            UnitOfMeasure uom = uomStr.isEmpty() ? null : UnitOfMeasure.valueOf(uomStr);

            // Поле 8: ID организации
            int orgId = Integer.parseInt(parts[8].trim());

            // Поле 9: Название организации
            String orgName = parts[9].trim();

            // Поле 10: Годовой оборот
            Float orgTurnover = numberFormat.parse(parts[10].trim()).floatValue();

            // Поле 11: Тип организации
            OrganizationType orgType = OrganizationType.valueOf(parts[11].trim());

            // Поле 12: Улица
            String street = parts[12].trim();

            // Поле 13: X локации
            Long locX = Long.parseLong(parts[13].trim());

            // Поле 14: Y локации
            Double locY = numberFormat.parse(parts[14].trim()).doubleValue();

            // Поле 15: Z локации
            Double locZ = numberFormat.parse(parts[15].trim()).doubleValue();

            // Поле 16: Название локации
            String locName = parts[16].trim();

            Location location = new Location(locX, locY, locZ, locName);
            Address address = new Address(street, location);
            Organization manufacturer = new Organization(orgId, orgName, orgTurnover, orgType, address);

            return new Product(id, name, coordinates, date, price, cost, uom, manufacturer);

        } catch (Exception e) {
            throw new IllegalArgumentException("Ошибка парсинга: " + e.getMessage(), e);
        }
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }
}