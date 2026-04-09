
package org.skypro.skyshop.search;

import org.skypro.skyshop.article.Article;
import org.skypro.skyshop.product.Product;

import java.util.Comparator;
import java.util.TreeSet;
import java.util.stream.Collectors;
import java.util.List;
import java.util.ArrayList;

public class SearchEngine {
private List<Searchable> items;
private Comparator<Searchable> comparator;

public SearchEngine(List<Searchable> items, Comparator<Searchable> comparator) {
    this.items = items;
    this.comparator = comparator;
}

// Конструктор с указанием capacity (создаёт пустой список с заданной начальной ёмкостью)
public SearchEngine(int capacity) {
    this.items = new ArrayList<>(capacity);
    // Устанавливаем компаратор по умолчанию: сначала по длине имени, затем лексикографически
    this.comparator = Comparator
            .comparing((Searchable s) -> s.getName().length())
            .thenComparing(Searchable::getName);
}

/**
 * Поиск элементов по поисковому запросу.
 * @param searchTerm поисковый запрос
 * @param exactMatch флаг точного совпадения (true — точное, false — частичное)
 * @return TreeSet найденных элементов, отсортированных согласно компаратору
 */
public TreeSet<Searchable> search(String searchTerm, boolean exactMatch) {
    return items.stream()
            .filter(item -> {
                if (exactMatch) {
                    return item.searchByNameExact(searchTerm);
                } else {
                    return item.searchByNamePartial(searchTerm);
                }
            })
            .collect(Collectors.toCollection(
                    () -> new TreeSet<>(comparator)
            ));
}

/**
 * Добавление продукта в поисковую систему.
 * @param product добавляемый продукт
 */
public void add(Product product) {
    items.add(product);
}

/**
 * Добавление статьи в поисковую систему.
 * @param article добавляемая статья
 */
public void add(Article article) {
    items.add(article);
}

/**
 * Поиск всех совпадений и возврат отсортированного набора.
 * @param searchTerm поисковый запрос
 * @return отсортированный TreeSet найденных элементов
 * @throws BestResultNotFound если ничего не найдено
 */
public TreeSet<Searchable> findAllMatchesAsSortedSet(String searchTerm) throws BestResultNotFound {
    TreeSet<Searchable> results = search(searchTerm, false); // используем частичный поиск

    if (results.isEmpty()) {
        throw new BestResultNotFound("По запросу '" + searchTerm + "' ничего не найдено");
    }

    return results;
}
}