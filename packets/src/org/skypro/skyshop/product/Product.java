package org.skypro.skyshop.product;
import jdk.internal.foreign.abi.VMStorage;
import org.skypro.skyshop.search.Searchable;

import java.util.List;

public class Product implements Searchable {
    private final String name;
    private double price;

    // Основной конструктор с валидацией
    public Product(String name, double price) throws Throwable {
        if (name == null || name.isBlank()) {
            throw new Throwable(
                    "Название продукта не может быть null или пустым (включая строки из пробелов)"
            );
        }
        this.name = name;
        this.price = price;
    }

    // Геттеры
    @Override
    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    // Методы поиска
    public boolean searchByNamePartial(String searchTerm) {
        return name.toLowerCase().contains(searchTerm.toLowerCase());
    }

    public boolean searchByNameExact(String searchTerm) {
        return name.equals(searchTerm);
    }

    @Override
    public String getSearchTerm() {
        return name;
    }

    @Override
    public String getContentType() {
        return "PRODUCT";
    }

    @Override
    public String getStringRepresentation() {
        return "Product: " + name + ", Price: " + price;
    }

    // Статический метод поиска продукта
    public static Product searchProductByName(String searchTerm, List<Product> products) {
        return products.stream()
                .filter(product ->
                        product.searchByNamePartial(searchTerm) ||
                                product.searchByNameExact(searchTerm)
                )
                .findFirst()
                .orElse(null);
    }

    public boolean isSpecial() {
        return false;
    }
}