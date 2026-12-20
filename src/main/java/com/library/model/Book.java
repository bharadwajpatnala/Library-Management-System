package com.library.model;

public class Book {
    private final String id;
    private final String isbn;
    private String title;
    private String author;
    private int publicationYear;
    private String genre;

    public Book(String id, String title, String author, String isbn, int publicationYear, String genre) {
        this.id = required(id, "Book ID");
        this.title = required(title, "Title");
        this.author = required(author, "Author");
        this.isbn = required(isbn, "ISBN");
        this.publicationYear = publicationYear;
        this.genre = genre == null || genre.trim().isEmpty() ? "General" : genre;
    }

    private String required(String value, String field) {
        if (value == null || value.trim().isEmpty())
            throw new IllegalArgumentException(field + " is required.");
        return value;
    }
    public String getId()
    {
        return id;
    }

    public String getIsbn()
    {
        return isbn;
    }

    public String getTitle()
    {
        return title;
    }

    public String getAuthor()
    {
        return author;
    }

    public int getPublicationYear()
    {
        return publicationYear;
    }

    public String getGenre()
    {
        return genre;
    }

    public void updateDetails(String title, String author, int year, String genre) {
        this.title = required(title, "Title");
        this.author = required(author, "Author");
        this.publicationYear = year;
        this.genre = genre == null || genre.trim().isEmpty() ? "General" : genre;
    }

    @Override
    public String toString() {
        return title + " by " + author + " (ISBN: " + isbn + ", " + publicationYear + ", " + genre + ")";
    }
}
