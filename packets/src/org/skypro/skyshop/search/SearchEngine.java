package org.skypro.skyshop.search;

import java.util.ArrayList;
import java.util.List;

public class SearchEngine {
    private final List<Searchable> items;

    public SearchEngine(int capacity) {
        this.items = new ArrayList<>(capacity);
    }

    public boolean add(Searchable item) {
        if (item == null) {
            return false;
        }
        return items.add(item);
    }

    public List<Searchable> findAllMatches(String search) throws BestResultNotFound {
        if (search == null || search.isBlank()) {
            throw new BestResultNotFound("Поисковый запрос пуст или равен null");
        }

        List<Searchable> matches = new ArrayList<>();
        int maxCount = 0;
        String searchLower = search.toLowerCase();

        // Сначала находим максимальное количество вхождений
        for (Searchable item : items) {
            if (item == null) continue;

            String term = item.getSearchTerm().toLowerCase();
            int count = countOccurrences(term, searchLower);

            if (count > maxCount) {
                maxCount = count;
            }
        }

        // Если maxCount == 0, значит, совпадений нет
        if (maxCount == 0) {
            throw new BestResultNotFound("Не найдено подходящего результата для запроса: '" + search + "'");
        }

        // Собираем все элементы с максимальным количеством вхождений
        for (Searchable item : items) {
            if (item == null) continue;

            String term = item.getSearchTerm().toLowerCase();
            int count = countOccurrences(term, searchLower);

            if (count == maxCount) {
                matches.add(item);
            }
        }

        return matches;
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