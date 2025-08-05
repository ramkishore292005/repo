// package com.example.demo.Model;

// import java.time.LocalDate;
// import jakarta.persistence.*;
// import lombok.Getter;
// import lombok.Setter;


// @Entity
// @Getter
// @Setter
// @Table(name = "Record")
// public class Record {
//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long recordId;

//     @ManyToOne(fetch = FetchType.LAZY)
//     @JoinColumn(name = "user_id", nullable = false)  // foreign key column
//     private User user;

//     @ManyToOne(fetch = FetchType.LAZY)
//     @JoinColumn(name = "book_id", nullable = false)  // foreign key column
//     private Book book;

//     private LocalDate borrowDate;
//     private LocalDate returnDate;
//     private boolean returned;
// }

