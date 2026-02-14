package org.skypro.skyshop;

import org.skypro.skyshop.article.Article;

import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.product.SimpleProduct;
import org.skypro.skyshop.search.BestResultNotFound;
import org.skypro.skyshop.search.SearchEngine;
import org.skypro.skyshop.search.Searchable;

import java.util.Arrays;


public class App {
    public static void main(String[] args) throws Throwable {
        SearchEngine searchEngine = new SearchEngine(5);

        // Добавляем корректные объекты
        searchEngine.add(new Product("Смартфон Apple iPhone 15", 79990.0));
        searchEngine.add(new Product("Ноутбук ASUS ZenBook", 129990.0));
        searchEngine.add(new Article("Обзор iPhone 15", "Подробный разбор нового смартфона от Apple"));

        System.out.println("=== Сценарий 1: Объект найден ===");
        try {
            Searchable result = searchEngine.findBestMatch("iPhone");
            System.out.println("Найден: " + result.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        System.out.println("\n=== Сценарий 2: Объект НЕ найден (исключение) ===");
        try {
            Searchable result = searchEngine.findBestMatch("холодильник");
            System.out.println("Найден: " + result.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        // === Тестирование невалидных данных для Product ===
        System.out.println("\n=== Сценарий 3: Product — имя null ===");
        try {
            new Product(null, 1000.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }

        System.out.println("\n=== Сценарий 4: Product — имя пустое (пробелы) ===");
        try {
            new Product("   ", 1000.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }

        // === Тестирование невалидных данных для SimpleProduct ===
        System.out.println("\n=== Сценарий 5: SimpleProduct — цена ≤ 0 ===");
        try {
            new SimpleProduct("Бюджетный телефон", 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }

        // === Тестирование невалидных данных для DiscountedProduct ===
        System.out.println("\n=== Сценарий 6: DiscountedProduct — базовая цена ≤ 0 ===");
        try {
            new DiscountedProduct("Скидка на товар", 0.0, 10.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        System.out.println("\n=== Сценарий 7: DiscountedProduct — скидка < 0% ===");
        try {
            new DiscountedProduct("Товар", 1000.0, -5.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }


        System.out.println("\n=== Сценарий 8: DiscountedProduct — скидка > 100% ===");
        try {
            new DiscountedProduct("Товар", 1000.0, 150.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}