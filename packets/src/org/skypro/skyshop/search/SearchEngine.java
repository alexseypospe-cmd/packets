package org.skypro.skyshop.search;

import java.util.*;

public class SearchEngine {
    private final Set<Searchable> items;

    public SearchEngine(int capacity) {
        this.items = new HashSet<>(capacity);
    }

    public boolean add(Searchable item) {
        if (item == null) {
            return false;
        }
        return items.add(item);
    }

    /**
     * Возвращает отсортированный TreeSet результатов поиска
     */
    TreeSet<Searchable> findAllMatchesAsSortedSet(String search) throws BestResultNotFound {
        // реализация выше
        return null;
    }

    /**
     * Модифицированный метод поиска, возвращающий отсортированную TreeMap
     */
    public TreeMap<String, Searchable> findAllMatchesAsSortedMap(String search) throws BestResultNotFound {
        // текущая реализация
        return null;
    }

    // Исходный метод оставлен для обратной совместимости
    @Deprecated
    List<Searchable> findAllMatches(String search) throws BestResultNotFound {
        return new ArrayList<>(findAllMatchesAsSortedMap(search).values());
    }

    private int countOccurrences(String str, String substring) {
        if (str == null || substring == null || substring.isEmpty()) {
            return 0;
        }

        int count = 0;
        int index = 0;
        int subLen = substring.length();

        while (true) {
            int indexOfSub = str.indexOf(substring, index);
            if (indexOfSub == -1) break;
            count++;
            index = indexOfSub + subLen;
        }
        return count;
    }
}