package bootcamp.hibernate_practical.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class BookResponse {
    private final Long id;
    private final String title;
    private final String author;
    private final String genre;
    private final int publicationYear;
    private final boolean available;
    private final boolean borrowedStatus;
}
