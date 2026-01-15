package org.skypro.skyshop.search;


public class SearchEngine {
    private final Searchable[] items;
    private int size = 0;


    public SearchEngine(int capacity) {
        this.items = new Searchable[capacity];
    }


    public boolean add(Searchable item) {
        if (size >= items.length) {
            return false; // Массив переполнен
        }
        items[size++] = item;
        return true;
    }


    public Searchable[] search(String query) {
        Searchable[] results = new Searchable[5];
        int resultCount = 0;

        for (int i = 0; i < size; i++) {
            Searchable item = items[i];
            if (item.getSearchTerm().toLowerCase().contains(query.toLowerCase())) {
                results[resultCount++] = item;
                // Прерываем цикл, если найдено 5 элементов
                if (resultCount == 5) {
                    break;
                }
            }
        }

        return results;
    }
}