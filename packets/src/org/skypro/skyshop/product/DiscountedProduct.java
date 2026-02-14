package org.skypro.skyshop.product;

public class DiscountedProduct extends Product {
    private final double discount;

    public DiscountedProduct(String name, double basePrice, double discount)
            throws IllegalArgumentException {

        super(name, basePrice); // Проверки name и basePrice уже в Product

        // Проверка скидки: от 0 до 100 включительно
        if (discount < 0 || discount > 100) {
            throw new IllegalArgumentException(
                    "Скидка должна быть в диапазоне от 0 до 10 packed 100%. Передано: " + discount + "%"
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
                ", Final Price: " + String.format("%.2f", getFinalPrice());
    }
}