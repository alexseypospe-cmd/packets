package org.skypro.skyshop.article;

import org.skypro.skyshop.search.Searchable;
import java.util.Objects;

public final class Article implements Searchable {
    private final String title;
    private final String text;

    public Article(String title, String text) {
        this.title = title;
        this.text = text;
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public String getText() {
        return text;
    }

    @Override
    public double getPrice() {
        return 0;
    }

    @Override
    public boolean searchByNamePartial(String searchTerm) {
        if (searchTerm == null || searchTerm.isBlank()) {
            return false;
        }
        return title.toLowerCase().contains(searchTerm.toLowerCase());
    }

    @Override
    public boolean searchByNameExact(String searchTerm) {
        if (searchTerm == null) {
            return false;
        }
        return title.equals(searchTerm);
    }

    @Override
    public String toString() {
        return title + "\n" + text;
    }

    @Override
    public String getSearchTerm() {
        // Термин поиска — заголовок и текст статьи, разделённые пробелом
        return title + " " + text;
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
        return "Article: " + title + " [" + getContentType() + "]";
    }

    @Override
    public boolean isSpecial() {
        return false;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Article article = (Article) obj;
        return Objects.equals(title, article.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title);
    }
}