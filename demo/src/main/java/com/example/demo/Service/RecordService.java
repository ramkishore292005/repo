// package com.example.demo.Service;

// import java.util.List;
// import java.util.Optional;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;
// import com.example.demo.Model.Record;
// import com.example.demo.Repository.RecordRepo;

// @Service
// public class RecordService {
//     @Autowired
//     private RecordRepo recordRepo;

//      public Record postrecord(Record record) {
//         return recordRepo.save(record);
//     }

//     public List<Record> getAllrecord() {
//         return recordRepo.findAll();
//     }

//     public Optional<Record> getrecordById(Long id) {
//         return recordRepo.findById(id);
//     }

//    public Record updaterecord(Long id, Record updatedrecord) {
//     return recordRepo.findById(id).map(record -> {
//         record.setUser(updatedrecord.getUser());
//         record.setBook(updatedrecord.getBook());
//         record.setBorrowDate(updatedrecord.getBorrowDate());
//         record.setReturnDate(updatedrecord.getReturnDate());
//         record.setReturned(updatedrecord.isReturned());
//         return recordRepo.save(record);
//     }).orElse(null);
//     }

//     public boolean deleterecord(Long id) {
//         if (recordRepo.existsById(id)) {
//             recordRepo.deleteById(id);
//             return true;
//         } else {
//             return false;
//         }
//     }
// }
