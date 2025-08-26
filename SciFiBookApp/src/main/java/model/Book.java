package model;

public class Book {
    private int bookID;
    private String title;
    private String author;
    private int pages;

    public Book() {
        this.bookID = 0;
        this.title = "";
        this.author = "";
        this.pages = 0;
    }

    public Book(int bookID, String title, String author, int pages) {
        this.bookID = bookID;
        this.title = title;
        this.author = author;
        this.pages = pages;
    }

    public int getBookID() { return bookID; }
    public void setBookID(int bookID) { this.bookID = bookID; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public int getPages() { return pages; }
    public void setPages(int pages) { this.pages = pages; }
}