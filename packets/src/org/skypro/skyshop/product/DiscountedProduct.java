package org.skypro.skyshop.product;

public class DiscountedProduct extends Product {
    private final double discount;

    public DiscountedProduct(String name, double basePrice, double discount) throws Throwable {
        super(name, basePrice); // В Product уже есть проверка name и basePrice

        // Проверка базовой цены (дополнительная гарантия, даже если в Product есть валидация)
        if (basePrice <= 0) {
            throw new Throwable(
                    "Цена товара должна быть строго больше 0. Передано: " + basePrice
            );
        }

        // Проверка скидки
        if (discount < 0 || discount > 100) {
            throw new Throwable(
                    "Скидка должна быть в диапазоне от 0 до 100%"
            );
        }

        this.discount = discount;
    }

    public double getDiscount() {
        return discount;
    }

    public double getFinalPrice() {
        return getPrice() * (1 - discount / 100);
    }

    @Override
    public String getStringRepresentation() {
        return "DiscountedProduct: " + getName() +
                ", Base Price: " + getPrice() +
                ", Discount: " + discount + "%" +
                ", Final Price: " + getFinalPrice();
    }
}