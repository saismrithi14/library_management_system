package com.accoliteLibrary.lib.service;

import com.accoliteLibrary.lib.dto.BookDTO;
import com.accoliteLibrary.lib.model.Book;
import com.accoliteLibrary.lib.repo.BookRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class BookService {

    @Autowired
    private BookRepo bookRepo;


    public void create(BookDTO dto) // the DTO will be passed as input to all these services
    {
        Book book = mapToBook(dto);
        bookRepo.save(book);
        System.out.println("Book has been added");
    }

    private Book mapToBook(BookDTO dto)
    {
        Book book = new Book();
        book.setAuthor(dto.getAuthor());
        book.setGenre(dto.getGenre());
        book.setBookname(dto.getBookname());
        return book;
    }

    public List<BookDTO> getAll()
    {
        List<BookDTO> books_DTO = new ArrayList<>();
        List<Book> book_list = bookRepo.findAll();
        for(Book book: book_list)
        {
            BookDTO dto = new BookDTO();
            dto.setAuthor(book.getAuthor());
            dto.setBookname(book.getBookname());
            dto.setGenre(book.getGenre());
            books_DTO.add(dto);
        }

        return books_DTO;
    }

    public BookDTO getById(int id)
    {
        Book book = bookRepo.findById(id).orElseThrow(()->new RuntimeException("Id not found"));
        BookDTO bookDTO = new BookDTO();
        bookDTO.setAuthor(book.getAuthor());
        bookDTO.setGenre(book.getGenre());
        bookDTO.setBookname(book.getBookname());

        return bookDTO;

    }

    public void deleteBookById(Integer id)
    {
        try
        {
            bookRepo.deleteById(id);
        }

        catch(EmptyResultDataAccessException e)
        {
            System.out.println("ID doesn't exist");
        }
    }

}
