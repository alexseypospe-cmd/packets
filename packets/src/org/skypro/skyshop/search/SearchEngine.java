package org.skypro.skyshop.search;

public class SearchEngine {
    private final Searchable[] items;
    private int size = 0;

    public SearchEngine(int capacity) {
        this.items = new Searchable[capacity];
    }

    public boolean add(Searchable item) {
        if (size >= items.length || item == null) {
            return false;
        }
        items[size++] = item;
        return true;
    }

    public Searchable findBestMatch(String search) throws BestResultNotFound {
        if (search == null || search.isBlank()) {
            throw new BestResultNotFound("Поисковый запрос пуст или равен null");
        }

        Searchable bestMatch = null;
        int maxCount = 0;
        String searchLower = search.toLowerCase();

        for (int i = 0; i < size; i++) {
            Searchable item = items[i];
            if (item == null) continue; // Защита от null в массиве

            String term = item.getSearchTerm().toLowerCase();
            int count = countOccurrences(term, searchLower);

            if (count > maxCount) {
                maxCount = count;
                bestMatch = item;
            }
        }

        if (bestMatch == null) {
            throw new BestResultNotFound("Не найдено подходящего результата для запроса: '" + search + "'");
        }

        return bestMatch;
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