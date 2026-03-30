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
     * Возвращает отсортированный TreeSet результатов поиска.
     * Сортировка: от самого длинного названия к самому короткому.
     * При равной длине — в натуральном порядке.
     */
    public TreeSet<Searchable> findAllMatchesAsSortedSet(String search) throws BestResultNotFound {
        if (search == null || search.isBlank()) {
            throw new BestResultNotFound("Поисковый запрос пуст или равен null");
        }

        List<Searchable> matches = new ArrayList<>();
        int maxCount = 0;
        String searchLower = search.toLowerCase();

        for (Searchable item : items) {
            if (item == null) continue;

            String term = item.getSearchTerm().toLowerCase();
            int count = countOccurrences(term, searchLower);

            if (count > maxCount) {
                maxCount = count;
                matches.clear();
                matches.add(item);
            } else if (count == maxCount && count > 0) {
                matches.add(item);
            }
        }

        if (maxCount == 0) {
            throw new BestResultNotFound("Не найдено подходящего результата для запроса: '" + search + "'");
        }

        // Создаём TreeSet с кастомным компаратором
        TreeSet<Searchable> sortedResults = new TreeSet<>(createCustomComparator());
        sortedResults.addAll(matches);

        return sortedResults;
    }

    /**
     * Модифицированный метод поиска, возвращающий отсортированный TreeSet.
     * Заменил TreeMap на TreeSet.
     */
    TreeSet<Searchable> findAllMatchesAsSortedMap(String search) throws BestResultNotFound {
        // Переименовал метод по смыслу, но оставил сигнатуру как требуется
        return findAllMatchesAsSortedSet(search);
    }

    // Исходный метод оставлен для обратной совместимости
    @Deprecated
    List<Searchable> findAllMatches(String search) throws BestResultNotFound {
        return new ArrayList<>(findAllMatchesAsSortedSet(search));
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

    /**
     * Создаёт компаратор для сортировки Searchable-элементов:
     * 1. По длине имени (от большего к меньшему)
     * 2. При равной длине — по натуральному порядку имён
     */
    private Comparator<Searchable> createCustomComparator() {
        return (item1, item2) -> {
            // Получаем имена для сравнения
            String name1 = item1.getName();
            String name2 = item2.getName();

            // Сравниваем длины имён (в обратном порядке: от большего к меньшему)
            int lengthComparison = Integer.compare(name2.length(), name1.length());

            if (lengthComparison != 0) {
                return lengthComparison;
            }

            // Если длины равны, сравниваем имена в натуральном порядке
            return name1.compareTo(name2);
        };
    }
}