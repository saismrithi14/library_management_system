package com.accoliteLibrary.lib.dto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookDTO {
    @NotBlank(message="Bookname cannot be empty")
    private String bookname;

    @NotBlank(message= "Genre cannot be empty")
    private String genre;

    @NotBlank(message="there has to be an author for the book")
    private String author;
}
