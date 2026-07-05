package bootcamp.hibernate_practical.service;

import bootcamp.hibernate_practical.dto.BookResponse;
import bootcamp.hibernate_practical.dto.CreateBookRequest;
import bootcamp.hibernate_practical.dto.UpdateBookRequest;
import bootcamp.hibernate_practical.entity.Book;
import bootcamp.hibernate_practical.repository.BookRepository;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import bootcamp.hibernate_practical.exception.*;

@Service
public class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public BookResponse createBook(CreateBookRequest request) {
        Book book = new Book(
                request.getTitle(),
                request.getAuthor(),
                request.getGenre(),
                request.getPublicationYear(),
                true
        );
        Book savedBook = bookRepository.save(book);
        return mapToResponse(savedBook);
    }

    public List<BookResponse> getAllBooks()
    {
        // Fetch all books from the repository
        List<BookResponse> bookResponses = new ArrayList<>();

        // Convert each Book entity into BookResponse DTO
        for (Book book : bookRepository.findAll())
        {
            bookResponses.add(mapToResponse(book));
        }

        // Return the list
        return bookResponses;
    }

    public BookResponse getBookById(Long id)
    {
        // Find the book by its ID
        Optional<Book> optionalBook = bookRepository.findById(id); // probably could use  .orElseThrow(() -> exception

        if (optionalBook.isPresent())
        {
            // Convert the entity to BookResponse
            return mapToResponse(optionalBook.get());
        }
        // Throw RuntimeException if not found
        throw new BookNotFoundException(id);
    }

    public BookResponse updateBook(Long id, UpdateBookRequest request)
    {
        // Find existing book
        Optional<Book> optionalBook = bookRepository.findById(id);


        if (optionalBook.isPresent())
        {
            //get book
            Book book = optionalBook.get();

            // Update its fields
            book.setTitle(request.getTitle());
            book.setAuthor(request.getAuthor());
            book.setGenre(request.getGenre());
            book.setPublicationYear(request.getPublicationYear());
            book.setAvailable(request.isAvailable());

            // Save the updated entity
            Book updatedBook = bookRepository.save(book);

            // Convert to BookResponse
            return mapToResponse(updatedBook);
        }

        // Throw RuntimeException if not found
        throw new BookNotFoundException(id);
    }

    public void deleteBook(Long id)
    {
        //try to delete book by id
        if (!bookRepository.existsById(id))
        {
            // Throw RuntimeException if not found
            throw new BookNotFoundException(id);
        }

        bookRepository.deleteById(id);
    }

    public List<BookResponse> findByAuthor(String author)
    {
        //find all books by author
        List<BookResponse> bookResponses = new ArrayList<>();

        for (Book book : bookRepository.findByAuthor(author))
        {
            bookResponses.add(mapToResponse(book));
        }

        return bookResponses;
    }

    public List<BookResponse> findAvailableBooks()
    {
        //find all available books
        List<BookResponse> bookResponses = new ArrayList<>();

        for (Book book : bookRepository.findByAvailableTrue())
        {
            bookResponses.add(mapToResponse(book));
        }

        return bookResponses;
    }

    private BookResponse mapToResponse(Book book)
    {
        // map Book to BookResponse
        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getGenre(),
                book.getPublicationYear(),
                book.isAvailable(),
                book.isBorrowedStatus()
        );
    }

    //new services borrow and return
    public BookResponse borrowBook(Long id)
    {
        Book book = bookRepository.findById(id).orElseThrow(() -> new BookNotFoundException(id));

        if (book.isBorrowedStatus())
        {
            throw new BookAlreadyBorrowedException(id);
        }

        book.setBorrowedStatus(true);
        book.setAvailable(false);

        return mapToResponse(bookRepository.save(book));
    }
    public BookResponse returnBook(Long id)
    {
        Book book = bookRepository.findById(id).orElseThrow(() -> new BookNotFoundException(id));

        if (!book.isBorrowedStatus())
        {
            throw new BookNotBorrowedException(id);
        }

        book.setBorrowedStatus(false);
        book.setAvailable(true);

        return mapToResponse(bookRepository.save(book));
    }
}
