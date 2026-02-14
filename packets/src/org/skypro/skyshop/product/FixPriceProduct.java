package org.skypro.skyshop.product;

public class FixPriceProduct extends Product {
    public static final int FIXED_PRICE = 999;

    public FixPriceProduct(String name) throws Throwable {
        // Валидация имени наследуется из Product
        super(name, FIXED_PRICE); // Передаём фиксированную цену в родительский класс
    }

    @Override
    public double getPrice() {
        return FIXED_PRICE;
    }

    @Override
    public boolean isSpecial() {
        return true; // Товар с фиксированной ценой — специальный
    }

    @Override
    public String toString() {
        String name = getName();
        return (name != null ? name : "Без названия") +
                ": Фиксированная цена " + FIXED_PRICE;
    }
}