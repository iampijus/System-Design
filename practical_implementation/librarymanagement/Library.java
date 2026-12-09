package practical_implementation.librarymanagement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Library {
    private List<Book> books=new ArrayList<>();

    public void addBook(Book book){
        if(book!=null){
            books.add(book);
        }
    }
    public void removeBook(Long id){
        Iterator<Book> it=books.iterator();
        while(it.hasNext()){
            Book book=it.next();
            if(book.getId().equals(id)){
                it.remove();
                break;
            }
        }
    }

    public List<Book> searchBook(String title) {
        List<Book> matchingBooks=new ArrayList<>();
        for(Book book: books){
            if(book.getTitle().equalsIgnoreCase(title)){
                matchingBooks.add(book);
            }
        }
        return matchingBooks;
    }

    public List<Book> getBooks(){
        return new ArrayList<>(books);
    }
}

