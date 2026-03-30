package org.skypro.skyshop.search;

public interface Searchable {


    String getTitle();

    String getText();

    double getPrice();

    // Методы поиска
    boolean searchByNamePartial(String searchTerm);

    boolean searchByNameExact(String searchTerm);

    String getSearchTerm();


    String getContentType();


    String getName();


    default String getStringRepresentation() {
        return getName() + " — " + getContentType();
    }

    boolean isSpecial();
}