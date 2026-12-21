package model;

public class Book extends LibraryItem {
    private String bookId;
    private String category;
    private double price;
    private boolean issued;

    public Book(String bookId, String title, String author,
                String category, double price) {
        super(title, author);
        this.bookId = bookId;
        this.category = category;
        this.price = price;
        this.issued = false;
    }

    public String getBookId() {
        return bookId;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public boolean isIssued() {
        return issued;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setIssued(boolean issued) {
        this.issued = issued;
    }

    public String getStatus() {
        return issued ? "Issued" : "Available";
    }

    @Override
    public void displayDetails() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + getTitle());
        System.out.println("Author: " + getAuthor());
        System.out.println("Category: " + category);
        System.out.println("Price: " + price);
        System.out.println("Status: " + getStatus());
    }
}
