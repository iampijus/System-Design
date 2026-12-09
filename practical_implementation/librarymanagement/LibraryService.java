package practical_implementation.librarymanagement;

import java.time.LocalDate;

public class LibraryService {
    public Loan borrowBook(Member member,Book b){
        if (member == null) {
            throw new IllegalArgumentException("Member cannot be null");
        }

        if (b == null) {
            throw new IllegalArgumentException("Book cannot be null");
        }

        if(b.isAvailable()){
            b.markAsBorrowed();
            Loan loan=new Loan();
            loan.setMember(member);
            loan.setBook(b);
            loan.setLoanDate(LocalDate.now());
            loan.setDueDate(LocalDate.now().plusDays(30));
            loan.setReturnDate(null);
            return loan;
        }
        return null;
    }

    public void returnBook(Loan loan){
        if(loan==null){
            throw new IllegalArgumentException("Loan can not be null");
        }

        if(loan.getReturnDate()!=null) {
            throw new IllegalArgumentException("The book is already returned");
        }
        loan.setReturnDate(LocalDate.now());
        loan.getBook().markAsReturned();
    }
}
