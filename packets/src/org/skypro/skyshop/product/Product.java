package org.skypro.skyshop.product;

import org.skypro.skyshop.search.Searchable;
import java.util.List;
import java.util.Objects;

@SuppressWarnings("UnusedDeclaration")
public abstract class Product implements Searchable {
    private final String name;
    private double price;

    // Основной конструктор с валидацией
    @SuppressWarnings("SpellCheckingInspection")
    protected Product(String name, double price) throws IllegalArgumentException {
        if (name == null) {
            throw new IllegalArgumentException("Название продукта не может быть null");
        }
        if (name.isBlank()) {
            throw new IllegalArgumentException(
                    "Название продукта не может быть пустым или состоять только из пробелов"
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

    @Override
    public double getPrice() {
        return price;
    }

    /**
     * Сеттер для изменения цены продукта
     */
    void setPrice(double price) throws IllegalArgumentException {
        if (price < 0) {
            throw new IllegalArgumentException("Цена не может быть отрицательной");
        }
        this.price = price;
    }

    // Методы поиска
    @Override
    public boolean searchByNamePartial(String searchTerm) {
        if (searchTerm == null || searchTerm.isBlank()) {
            return false;
        }
        return name.toLowerCase().contains(searchTerm.toLowerCase());
    }

    @Override
    public boolean searchByNameExact(String searchTerm) {
        if (searchTerm == null) {
            return false;
        }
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
    static Product searchProductByName(String searchTerm, List<Product> products) {
        return products.stream()
                .filter(product ->
                        product.searchByNamePartial(searchTerm) ||
                                product.searchByNameExact(searchTerm)
                )
                .findFirst()
                .orElse(null);
    }

    @Override
    public boolean isSpecial() {
        return false;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Product product = (Product) obj;
        return Objects.equals(name, product.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}