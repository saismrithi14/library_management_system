package com.accoliteLibrary.lib.controller;
import com.accoliteLibrary.lib.dto.BookDTO;
import com.accoliteLibrary.lib.model.Book;
import com.accoliteLibrary.lib.service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Validated
@RequestMapping("/library/book")

public class BookController {
    @Autowired
    BookService bookService;


    @GetMapping("/all")
    public List<BookDTO> getAll()
    {
        return bookService.getAll();
    }

    @PostMapping("/create")
    public void create(@Valid @RequestBody BookDTO dto)
    {

        System.out.println("VALIDATION FAILED TO STOP THIS! Name is: " + dto.getBookname());
        bookService.create(dto);
    }

    @GetMapping("/{id}")

    public BookDTO getById(@Valid @PathVariable int id)
    {
        return bookService.getById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteBookByid(Integer id)
    {
        bookService.deleteBookById(id);
    }



}
