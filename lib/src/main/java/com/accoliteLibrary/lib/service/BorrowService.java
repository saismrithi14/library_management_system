package com.accoliteLibrary.lib.service;

import com.accoliteLibrary.lib.model.Book;
import com.accoliteLibrary.lib.model.BorrowRecord;
import com.accoliteLibrary.lib.model.Member;
import com.accoliteLibrary.lib.repo.BookRepo;
import com.accoliteLibrary.lib.repo.BorrowRecordRepo;
import com.accoliteLibrary.lib.repo.MemberRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import lombok.Builder;

@Builder
@Service
@RequiredArgsConstructor
@Transactional
public class BorrowService {

    private final BorrowRecordRepo borrowRecordRepo;
    private final BookRepo bookRepo;
    private final MemberRepo memberRepo;

    // Borrow a book
    public BorrowRecord borrow(Integer bookId, Integer memberId) {

        Book book = bookRepo.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        Member member = memberRepo.findById(memberId)
                .orElseThrow(() -> new RuntimeException("Member not found"));

        // Check if book is already borrowed
        if (borrowRecordRepo.findByBookIdAndReturnTimeIsNull(bookId).isPresent()) {
            throw new RuntimeException("Book is already borrowed");
        }

        // Create BorrowRecord using Lombok builder
        BorrowRecord record = BorrowRecord.builder()
                .book(book)
                .member(member)
                .borrowTime(LocalDateTime.now())
                .returnTime(null)
                .build();

        return borrowRecordRepo.save(record);
    }

    // Return a book
    public BorrowRecord returnBook(Integer bookId) {

        BorrowRecord record = borrowRecordRepo
                .findByBookIdAndReturnTimeIsNull(bookId)
                .orElseThrow(() -> new RuntimeException("Book is not currently borrowed"));

        record.setReturnTime(LocalDateTime.now());
        return borrowRecordRepo.save(record);
    }
}
