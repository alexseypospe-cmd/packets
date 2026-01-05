package org.skypro.skyshop;

import org.skypro.skyshop.basket.ProductBasket;

import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.product.SimpleProduct;


public class App {
    public static void main (String[] args){
        ProductBasket basket = new ProductBasket();
        // Создаём несколько продуктов
        SimpleProduct a1 = new SimpleProduct("Кофемашина", 15000);
        DiscountedProduct a2 = new DiscountedProduct("Ноутбук", 70000, 15); // 15% скидка
        FixPriceProduct a3 = new FixPriceProduct("Кружка");
        FixPriceProduct a4 = new FixPriceProduct("Блокнот");
        DiscountedProduct a5 = new DiscountedProduct("Наушники", 5000, 20); // 20% скидка
        Product a6 = new SimpleProduct("Телефон", 16000); // Этот не поместится


        System.out.println("=== Добавление продуктов в корзину ===");
        basket.addProduct(a1);
        basket.addProduct(a2);
        basket.addProduct(a3);
        basket.addProduct(a4);
        basket.addProduct(a5);

        System.out.println("\n=== Попытка добавить продукт в заполненную корзину ===");
        basket.addProduct(a6);
        System.out.println("\n=== Печать содержимого корзины ===");
        basket.printContents();
        System.out.println("\n=== Получение стоимости корзины ===");
        int totalCost = basket.getTotalCost();
        System.out.println("Общая стоимость: " + totalCost + " руб.");
        System.out.println("Есть ли в корзине «Ноутбук»? " + basket.containsProduct("Ноутбук"));
        System.out.println("Есть ли в корзине «Телефон»? " + basket.containsProduct("Телефон"));

        System.out.println("\n=== Очистка корзины ===");
        basket.clear();
        System.out.println("\n=== Печать содержимого пустой корзины ===");
        basket.printContents();
        System.out.println("\n=== Получение стоимости пустой корзины ===");
        int emptyCost = basket.getTotalCost();
        System.out.println("Стоимость пустой корзины: " + emptyCost + " руб.");

    }
}
