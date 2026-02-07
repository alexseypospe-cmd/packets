package org.skypro.skyshop.product;


public class SimpleProduct extends Product {
    // Поле price можно убрать, если Product уже хранит цену
    // private final int price;

    public SimpleProduct(String name, int price) throws Throwable {
        // 1. Валидация имени (делегируется в Product)
        // 2. Валидация цены
        if (price <= 0) {
            throw new Throwable(
                    "Цена товара должна быть строго больше 0. Передано: " + price
            );
        }

        // Передаём цену в родительский класс
        super(name, price);

        // Если нужно хранить локально — оставьте, но это избыточно
        // this.price = price;
    }

    @Override
    public double getPrice() {
        // Возвращаем цену из родительского класса
        return super.getPrice();
    }

    @Override
    public boolean isSpecial() {
        return false; // Обычный товар — не специальный
    }
}