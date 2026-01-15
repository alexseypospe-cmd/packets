package org.skypro.skyshop.product;
import org.skypro.skyshop.search.Searchable;

public class Product implements Searchable {
    private final String name;
    private final double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public String getName() {
        // Имя объекта — название товара
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String getSearchTerm() {
        // Термин поиска — имя товара
        return name;
    }

    @Override
    public String getContentType() {
        // Тип контента для товара
        return "PRODUCT";
    }

    @Override
    public String getStringRepresentation() {
        return Searchable.super.getStringRepresentation();
    }
}