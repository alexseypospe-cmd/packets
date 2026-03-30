package org.skypro.skyshop.product;


public class SimpleProduct extends Product {
    public SimpleProduct(String name, double price) throws IllegalArgumentException {
        super(name, price);

        // Дополнительная проверка: цена должна быть строго больше нуля
        if (price <= 0) {
            throw new IllegalArgumentException(
                    "Цена товара должна быть строго больше 0. Передано: " + price
            );
        }
    }

    @Override
    public boolean isSpecial() {
        return false; // Обычный товар
    }
}