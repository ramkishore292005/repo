// package com.example.demo.Controller;

// import java.util.List;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.HttpStatus;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.DeleteMapping;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.PathVariable;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.PutMapping;
// import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.RestController;
// import com.example.demo.Model.Record;
// import com.example.demo.Service.RecordService;

// @RestController
// public class RecordController {

//     @Autowired
//     private RecordService recService;

//     @PostMapping("/addrec")
//     public ResponseEntity<Record> addrecord(@RequestBody Record record) {
//         return new ResponseEntity<>(recService.postrecord(record), HttpStatus.CREATED);
//     }

//     @GetMapping("/allrec")
//     public ResponseEntity<List<Record>> getAllrecord() {
//         return new ResponseEntity<>(recService.getAllrecord(), HttpStatus.OK);
//     }

//     @PutMapping("/updaterec/{id}")
//     public ResponseEntity<Record> updaterecord(@PathVariable Long id, @RequestBody Record record) {
//         Record updatedrecord = recService.updaterecord(id, record);
//         if (updatedrecord != null) {
//             return new ResponseEntity<>(updatedrecord, HttpStatus.OK);
//         } else {
//             return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//         }
//     }

//     @DeleteMapping("/deleterec/{id}")
//     public ResponseEntity<Void> deleterecord(@PathVariable Long id) {
//         boolean deleted = recService.deleterecord(id);
//         if (deleted) {
//             return new ResponseEntity<>(HttpStatus.NO_CONTENT);
//         } else {
//             return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//         }
//     }
// }
