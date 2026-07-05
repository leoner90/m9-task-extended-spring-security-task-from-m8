package bootcamp.hibernate_practical.dto;

import lombok.Getter;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Getter
public class  CreateBookRequest
{
    @NotBlank(message = "Title is required")
    private String title;
    @NotBlank(message = "Author is required")
    private String author;
    @NotBlank(message = "Genre is required")
    private String genre;
    @Min(value = 1600, message = "Publication year must be at least 1600")
    @Max(value = 2026, message = "Publication year must be at most 2026")
    private int publicationYear;
}
