package org.skypro.skyshop.product;

public class DiscountedProduct extends Product{
    private final int basePrice;
    private final int discountPercent;

    public DiscountedProduct(String name, int basePrice, int discountPercent) {
        super(name);
        this.basePrice = basePrice;
        this.discountPercent = discountPercent;
    }
    @Override
    public int getPrice() {
        // Рассчитываем цену со скидкой: базовая цена - (скидка в процентах от базовой цены)
        return basePrice - (basePrice * discountPercent / 100);
    }

    // Геттеры для доступа к полям (опционально)
    public int getBasePrice() {
        return basePrice;
    }

    public int getDiscountPercent() {
        return discountPercent;
    }
    @Override
    public boolean isSpecial() {
        return true; // Товар со скидкой — специальный
    }

    @Override
    public String toString() {
        return getName() + ": " + getPrice() + " (" + discountPercent + "%)";
    }

}
