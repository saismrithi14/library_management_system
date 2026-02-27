package com.accoliteLibrary.lib.repo;

import com.accoliteLibrary.lib.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepo  extends JpaRepository<Book , Integer> {}
