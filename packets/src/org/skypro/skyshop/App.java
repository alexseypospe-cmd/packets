import org.skypro.skyshop.article.Article;
import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.search.BestResultNotFound;
import org.skypro.skyshop.search.SearchEngine;
import org.skypro.skyshop.search.Searchable;
import org.skypro.skyshop.basket.ProductBasket;

import java.util.List;
import java.util.TreeMap;

class App {
    static void main(String[] args) throws IllegalArgumentException, org.skypro.skyshop.product.IllegalArgumentException {
        // Создаём поисковую систему с указанием capacity
        SearchEngine searchEngine = new SearchEngine(10);
        ProductBasket basket = new ProductBasket();

        // Добавляем продукты в корзину для демонстрации
        Product phone = new Product("Смартфон Apple iPhone 15", 79990.0) {
            @Override
            public String getTitle() {
                return "";
            }

            @Override
            public String getText() {
                return "";
            }
        };
        Product laptop = new Product("Ноутбук ASUS ZenBook", 129990.0) {
            @Override
            public String getTitle() {
                return "";
            }

            @Override
            public String getText() {
                return "";
            }
        };
        Product headphones = new Product("Наушники Sony WH-1000XM4", 29990.0) {
            @Override
            public String getTitle() {
                return "";
            }

            @Override
            public String getText() {
                return "";
            }
        };
        Product duplicatePhone = new Product("Смартфон Apple iPhone 15", 79990.0) {
            @Override
            public String getTitle() {
                return "";
            }

            @Override
            public String getText() {
                return "";
            }
        }; // Дубликат

        basket.addProduct(phone);
        basket.addProduct(laptop);
        basket.addProduct(headphones); // Исправлено: было headphones
        basket.addProduct(duplicatePhone);

        System.out.println("=== Изначальное содержимое корзины ===");
        basket.printContents();
        System.out.println();

        // === Сценарий 1: Удалить существующий продукт из корзины ===
        System.out.println("=== Сценарий 1: Удаление существующего продукта ===");
        List<Product> removedProducts = basket.removeProductsByName("Смартфон Apple iPhone 15");

        // Вывести удалённые продукты на экран
        System.out.println("Удалённые продукты:");
        if (removedProducts.isEmpty()) {
            System.out.println("Список пуст");
        } else {
            for (Product product : removedProducts) {
                System.out.println("- " + product.getName() + " (цена: " + product.getPrice() + ")");
            }
        }

        // Вывести содержимое корзины с помощью метода printContents
        System.out.println("\nСодержимое корзины после удаления:");
        basket.printContents();
        System.out.println();

        // === Сценарий 2: Удалить несуществующий продукт ===
        System.out.println("=== Сценарий 2: Удаление несуществующего продукта ===");
        List<Product> removedNonExistent = basket.removeProductsByName("Холодильник Samsung");

        // Проверить, что список удалённых продуктов пустой и вывести сообщение «Список пуст»
        System.out.println("Удалённые продукты:");
        if (removedNonExistent.isEmpty()) {
            System.out.println("Список пуст");
        } else {
            for (Product product : removedNonExistent) {
                System.out.println("- " + product.getName());
            }
        }

        // Вывести содержимое корзины на экран
        System.out.println("\nСодержимое корзины после попытки удаления несуществующего продукта:");
        basket.printContents();
        System.out.println();

        // === Остальная часть оригинального кода (поиск и тестирование валидации) ===
        // Добавляем корректные объекты в поисковую систему
        try {
            searchEngine.add(new Product("Смартфон Apple iPhone 15", 79990.0) {
                @Override
                public String getTitle() {
                    return "";
                }

                @Override
                public String getText() {
                    return "";
                }
            });
            searchEngine.add(new Product("Ноутбук ASUS ZenBook", 129990.0) {
                @Override
                public String getTitle() {
                    return "";
                }

                @Override
                public String getText() {
                    return "";
                }
            });
            searchEngine.add(new Article("Обзор iPhone 15", "Подробный разбор нового смартфона от Apple"));
        } catch (Exception e) {
            System.err.println("Ошибка при добавлении элементов в поисковую систему: " + e.getMessage());
        }

        System.out.println("=== Сценарий 3: Объект найден ===");
        try {
            TreeMap<String, Searchable> resultMap = searchEngine.findAllMatchesAsSortedMap("iPhone");
            System.out.println("Найденные объекты (отсортировано по имени):");
            for (Searchable item : resultMap.values()) {
                System.out.println("- " + item.getName());
            }
        } catch (BestResultNotFound e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        System.out.println("\n=== Сценарий 4: Объект НЕ найден (исключение) ===");
        try {
            TreeMap<String, Searchable> resultMap = searchEngine.findAllMatchesAsSortedMap("холодильник");
            System.out.println("Найденные объекты:");
            for (Searchable item : resultMap.values()) {
                System.out.println("- " + item.getName());
            }
        } catch (BestResultNotFound e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}