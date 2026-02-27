package com.accoliteLibrary.lib.model;
import jakarta.persistence.*;
import lombok.*;
import java.time.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BorrowRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int borrow_id;
    @ManyToOne
    private Book book;

    @ManyToOne
    private Member member;

    private LocalDateTime borrowTime;
    private LocalDateTime returnTime;

}
