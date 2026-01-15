package org.skypro.skyshop;

import org.skypro.skyshop.article.Article;

import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.search.SearchEngine;
import org.skypro.skyshop.search.Searchable;

import java.util.Arrays;


public class App {
    public static void main (String[] args) {
        SearchEngine searchEngine = new SearchEngine(10);

        searchEngine.add(new Product("Смартфон", 79990.0));
        searchEngine.add(new Product("Ноутбук", 129990.0));
        searchEngine.add(new Product("Планшет", 54990.0));
        searchEngine.add(new Product("Наушники", 29990.0));
        searchEngine.add(new Product("Кофемашина", 15990.0));


        // Создаём статьи (Article) и добавляем их в поисковую систему
        searchEngine.add(new Article("Обзор смартфона", "В этом обзоре мы рассмотрим основные характеристики и функции современного смартфона."));
        searchEngine.add(new Article("Как выбрать ноутбук", "Советы по выбору ноутбука: на что обратить внимание при покупке."));
        searchEngine.add(new Article("Преимущества планшетов", "Почему планшеты становятся всё популярнее: основные плюсы использования."));
        searchEngine.add(new Article("Лучшие наушники 2024", "Рейтинг лучших наушников этого года: топ-5 моделей."));
        searchEngine.add(new Article("Кофемашины для дома", "Как выбрать кофемашину для домашнего использования: рекомендации и обзоры."));

        // Демонстрируем функциональность поиска с разными запросами
        System.out.println("Поиск по запросу 'смартфон':");
        Searchable[] results1 = searchEngine.search("смартфон");
        System.out.println(Arrays.toString(results1));

        System.out.println("\nПоиск по запросу 'ноутбук':");
        Searchable[] results2 = searchEngine.search("ноутбук");
        System.out.println(Arrays.toString(results2));

        System.out.println("\nПоиск по запросу 'кофе':");
        Searchable[] results3 = searchEngine.search("кофе");
        System.out.println(Arrays.toString(results3));

        System.out.println("\nПоиск по запросу 'обзор':");
        Searchable[] results4 = searchEngine.search("обзор");
        System.out.println(Arrays.toString(results4));

        System.out.println("\nПоиск по запросу 'лучшие':");
        Searchable[] results5 = searchEngine.search("лучшие");
        System.out.println(Arrays.toString(results5));
    }
}