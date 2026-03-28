package org.skypro.skyshop.article;

import org.skypro.skyshop.search.Searchable;

public final class Article implements Searchable {
    private final String title;
    private final String text;

    public Article(String title, String text) {
        this.title = title;
        this.text = text;
    }

    public String getTitle() {
        return title;
    }

    public String getText() {
        return text;
    }

    @Override
    public String toString() {
        return title + "\n" + text;
    }

    @Override
    public String getSearchTerm() {
        // Термин поиска — название и текст статьи (как в toString)
        return toString();
    }

    @Override
    public String getContentType() {
        // Тип контента для статьи
        return "ARTICLE";
    }

    @Override
    public String getName() {
        // Имя объекта — заголовок статьи
        return title;
    }


    @Override
    public String getStringRepresentation() {
        return Searchable.super.getStringRepresentation();
    }
}