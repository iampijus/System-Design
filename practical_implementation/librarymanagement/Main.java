package practical_implementation.librarymanagement;

public class Main {
    public static void main(String[] args){
        Library library=new Library();

        Book book1=new Book(1L,"Book Title 1","Author 1",true);
        Book book2=new Book(2L,"Book Title 2","Author 2",true);

        library.addBook(book1);
        library.addBook(book2);

        Member member=new Member(100L,"John Deo");

        LibraryService libraryService=new LibraryService();

        // Borrow a book
        Loan loan=libraryService.borrowBook(member,book1);
        if(loan!=null){
            System.out.println("Book borrowed successfully. Due date: "+loan.getDueDate());
        }else{
            System.out.println("Book is unavailable");
        }

        // Return a book
        if(loan!=null){
            libraryService.returnBook(loan);
            System.out.println("Book returned successfully.");
        }else{
            System.out.println("No loan record found.");
        }
    }
}
