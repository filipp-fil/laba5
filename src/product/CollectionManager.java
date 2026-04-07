package product;

import java.util.LinkedHashSet;

/**
 * Менеджер для управления коллекцией продуктов.
 * Отвечает за все операции с коллекцией: добавление, удаление, поиск, обновление.
 */
public class CollectionManager {
    private final LinkedHashSet<Product> collection;

    /**
     * Конструктор с пустой коллекцией.
     */
    public CollectionManager() {
        this.collection = new LinkedHashSet<>();
    }

    /**
     * Конструктор с существующей коллекцией.
     * @param collection начальная коллекция
     */
    public CollectionManager(LinkedHashSet<Product> collection) {
        this.collection = collection != null ? collection : new LinkedHashSet<>();
        syncIdsIfNeeded();
    }

    /**
     * Синхронизирует ID только если коллекция не пуста.
     */
    private void syncIdsIfNeeded() {
        if (collection != null && !collection.isEmpty()) {
            syncIds();
        }
    }

    /**
     * Синхронизирует статические счетчики ID с текущей коллекцией.
     */
    private void syncIds() {
        Product.syncNextId(collection);

        // Собираем все организации из продуктов для синхронизации их ID
        java.util.Set<Organization> organizations = new java.util.HashSet<>();
        for (Product p : collection) {
            organizations.add(p.getManufacturer());
        }
        Organization.syncNextId(organizations);
    }

    /**
     * Получить всю коллекцию.
     * @return коллекция продуктов
     */
    public LinkedHashSet<Product> getCollection() {
        return collection;
    }



    /**
     * Найти продукт по ID.
     * @param id идентификатор продукта
     * @return найденный продукт или null
     */
    public Product findById(long id) {
        for (Product product : collection) {
            if (product.getId() == id) {
                return product;
            }
        }
        return null;
    }

    /**
     * Удалить продукт по ID.
     * @param id идентификатор продукта
     * @return true если продукт найден и удалён
     */
    public boolean removeById(long id) {
        return collection.removeIf(p -> p.getId() == id);
    }

    /**
     * Очистить коллекцию.
     */
    public void clear() {
        collection.clear();
    }

    /**
     * Получить размер коллекции.
     * @return количество элементов
     */
    public int size() {
        return collection.size();
    }

    /**
     * Проверить, пуста ли коллекция.
     * @return true если коллекция пуста
     */
    public boolean isEmpty() {
        return collection.isEmpty();
    }

    /**
     * Найти максимальный элемент (по manufactureCost).
     * @return максимальный продукт или null если коллекция пуста
     */
    public Product findMax() {
        if (collection.isEmpty()) return null;
        Product max = null;
        for (Product p : collection) {
            if (max == null || p.compareTo(max) > 0) {
                max = p;
            }
        }
        return max;
    }

    /**
     * Найти минимальный элемент (по manufactureCost).
     * @return минимальный продукт или null если коллекция пуста
     */
    public Product findMin() {
        if (collection.isEmpty()) return null;
        Product min = null;
        for (Product p : collection) {
            if (min == null || p.compareTo(min) < 0) {
                min = p;
            }
        }
        return min;
    }

    /**
     * Удалить все продукты, у которых manufactureCost больше заданного.
     * @param thresholdProduct продукт-порог
     * @return количество удалённых элементов
     */
    public int removeGreater(Product thresholdProduct) {
        int removed = 0;
        java.util.Iterator<Product> iterator = collection.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().compareTo(thresholdProduct) > 0) {
                iterator.remove();
                removed++;
            }
        }
        return removed;
    }
    /**
     * Добавить продукт в коллекцию.
     * @param product добавляемый продукт
     * @return true если добавление успешно
     */
    public boolean addProduct(Product product) {
        return collection.add(product);
    }
    /**
     * Удалить продукт из коллекции.
     * @param product удаляемый продукт
     * @return true если удаление успешно
     */
    public boolean removeProduct(Product product) {
        return collection.remove(product);
    }
}