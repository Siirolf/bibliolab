package fr.cours.bibliolab_api.dto;

import fr.cours.bibliolab_api.entity.Book;

public record BookResponse(
        Long id,
        String title,
        Integer publicationYear,
        Long authorId,
        String authorName,
        Long themeId,
        String themeName
) {

    public static BookResponse from(Book book) {
        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getPublicationYear(),
                book.getAuthor().getId(),
                book.getAuthor().getName(),
                book.getTheme().getId(),
                book.getTheme().getName());
    }
}