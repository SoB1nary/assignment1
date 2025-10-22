package shop;

public class Book extends Products {
    private String author;

    public Book(Integer count, String name, float cost, String author) {
        super(count, name, cost);
        this.author = author;
    }
}
