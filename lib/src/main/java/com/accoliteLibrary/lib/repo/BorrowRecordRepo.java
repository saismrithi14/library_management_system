package com.accoliteLibrary.lib.repo;
import com.accoliteLibrary.lib.model.BorrowRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BorrowRecordRepo extends JpaRepository<BorrowRecord, Integer> {
    Optional<BorrowRecord> findByBookIdAndReturnTimeIsNull(Integer bookId);
}
