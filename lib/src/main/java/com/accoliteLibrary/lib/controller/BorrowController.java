package com.accoliteLibrary.lib.controller;

import com.accoliteLibrary.lib.model.BorrowRecord;
import com.accoliteLibrary.lib.service.BorrowService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/library/borrow")
@RequiredArgsConstructor
    public class BorrowController {

        private final BorrowService borrowService;

        @PostMapping("/{bookId}/member/{memberId}")
        public ResponseEntity<BorrowRecord> borrowBook(
                @PathVariable Integer bookId,
                @PathVariable Integer memberId) {

            BorrowRecord record = borrowService.borrow(bookId, memberId);
            return ResponseEntity.ok(record);
        }

        // 2️⃣ Return a book
        @PostMapping("/return/{bookId}")
        public ResponseEntity<BorrowRecord> returnBook(@PathVariable Integer bookId) {

            BorrowRecord record = borrowService.returnBook(bookId);
            return ResponseEntity.ok(record);
        }
    }

