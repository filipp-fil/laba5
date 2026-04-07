package product;

/**
 * Главный класс приложения.
 * Содержит только точку входа в программу.
 */
public class ProductApp {

    /**
     * Точка входа в приложение.
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {

        String fileName = System.getenv("PRODUCT_FILE");
        if (fileName == null || fileName.isEmpty()) {
            fileName = "products.csv";
        }


        ConsoleApplication app = new ConsoleApplication(fileName);
        app.run();
    }
}