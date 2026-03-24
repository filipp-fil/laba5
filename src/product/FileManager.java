package product;

import java.io.*;
import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.Scanner;

public class FileManager {
    private String fileName;

    public FileManager(String fileName) {
        this.fileName = fileName;
    }

    public LinkedHashSet<Product> loadFromFile() throws IOException {
        LinkedHashSet<Product> products = new LinkedHashSet<>();
        File file = new File(fileName);

        if (!file.exists()) {
            System.out.println("Файл не найден, создаём новую коллекцию");
            return products;
        }

        if (!file.canRead()) {
            throw new IOException("Нет прав на чтение файла");
        }

        try (Scanner scanner = new Scanner(new FileInputStream(file))) {
            int lineNum = 0;
            while (scanner.hasNextLine()) {
                lineNum++;
                String line = scanner.nextLine().trim();
                if (line.isEmpty()) continue;

                try {
                    Product product = parseProduct(line);
                    if (product != null) {
                        products.add(product);
                    }
                } catch (Exception e) {
                    System.err.println("Ошибка в строке " + lineNum + ": " + e.getMessage());
                }
            }
        }

        System.out.println("Загружено продуктов: " + products.size());
        return products;
    }

    public void saveToFile(LinkedHashSet<Product> products) throws IOException {
        try (BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(fileName))) {
            for (Product product : products) {
                String line = product.toCsvString() + "\n";
                bos.write(line.getBytes());
            }
        }
        System.out.println("Сохранено продуктов: " + products.size());
    }

    private Product parseProduct(String csvLine) {
        String[] parts = csvLine.split(",", -1);
        if (parts.length < 17) {
            throw new IllegalArgumentException("Недостаточно данных");
        }

        try {
            long id = Long.parseLong(parts[0]);
            String name = parts[1];
            Float x = Float.parseFloat(parts[2]);
            Double y = Double.parseDouble(parts[3]);
            Coordinates coordinates = new Coordinates(x, y);
            LocalDate date = LocalDate.parse(parts[4]);
            Integer price = Integer.parseInt(parts[5]);
            Float cost = Float.parseFloat(parts[6]);
            UnitOfMeasure uom = parts[7].isEmpty() ? null : UnitOfMeasure.valueOf(parts[7]);

            Organization manufacturer = new Organization(
                    Integer.parseInt(parts[8]),
                    parts[9],
                    Float.parseFloat(parts[10]),
                    OrganizationType.valueOf(parts[11]),
                    new Address(parts[12], new Location(
                            Long.parseLong(parts[13]),
                            Double.parseDouble(parts[14]),
                            Double.parseDouble(parts[15]),
                            parts[16]
                    ))
            );

            return new Product(id, name, coordinates, date, price, cost, uom, manufacturer);
        } catch (Exception e) {
            throw new IllegalArgumentException("Ошибка парсинга: " + e.getMessage());
        }
    }
}