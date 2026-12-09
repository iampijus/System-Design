package practical_implementation.librarymanagement;

public class Book {
    private Long id;
    private String title;
    private String author;
    private boolean available;


    public Book(Long id, String title, String author, boolean available) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.available = available;
    }

    public boolean isAvailable(){
        return available;
    }
    public void markAsBorrowed(){
        this.available=false;
    }
    public void markAsReturned(){
        this.available=true;
    }
    public Long getId(){
        return this.id;
    }
    public String getTitle(){
        return this.title;
    }

}
