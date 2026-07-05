package bootcamp.hibernate_practical.exception;

public class BookNotBorrowedException extends RuntimeException
{
    public BookNotBorrowedException(Long id)
    {
        super("Book with id " + id + " is not currently borrowed");
    }
}
