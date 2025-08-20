//package net.engineeringdigest.journalApp.controller;
//
//
//import net.engineeringdigest.journalApp.entity.JournalEntry;
//import net.engineeringdigest.journalApp.service.JournalEntryService;
//import org.bson.types.ObjectId;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.*;
//
//@RestController
//@RequestMapping("/journalv2") //inke functions(enpoints) pr koi path nhi diya toh get ki call pr get wala aur post ki call pr post wala chalega
//public class JournalEntryControllerV2 {
//
//    @Autowired
//    private JournalEntryService journalEntryService;
//
//
//
//    @GetMapping //without path same type of request ke do endpoints nhi ban skte
//    public ResponseEntity<List<JournalEntry>> getAll(){
//        List<JournalEntry> jel=journalEntryService.getAll();
//        if (jel!=null && !jel.isEmpty()){
//            return new ResponseEntity<>(jel,HttpStatus.OK);
//        }
//        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//    }
//
//
//    @PostMapping("{username}")
//    public ResponseEntity<JournalEntry> createEntry(@RequestBody JournalEntry je,@PathVariable String username){
//        try {
//            journalEntryService.saveEntry(je, username);
//            return new ResponseEntity<>(je,HttpStatus.OK);
//        }
//        catch (Exception e){
//            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
//
//        }
//    }
//
//    @GetMapping("/id/{id}")
//    public ResponseEntity<JournalEntry> getById(@PathVariable ObjectId id){
//        Optional<JournalEntry> je= journalEntryService.getById(id);
//        if (je.isPresent()){
//            return new ResponseEntity(je.get(), HttpStatus.OK);
//        }
//        return new ResponseEntity(HttpStatus.NOT_FOUND);
//    }
//
//
//    @DeleteMapping("/id/{id}")
//    public ResponseEntity<?> delById(@PathVariable ObjectId id,String username){
//        journalEntryService.delByID(id,username);
//        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
//    }
//
//    @PutMapping("/id/{id}")
//    public ResponseEntity<?> updateByID(@PathVariable ObjectId id,@RequestBody JournalEntry newEntry){
////        JournalEntry old=journalEntryService.getById(id).orElse(null);
////        if(old!=null){
////            old.setTitle(newEntry.getTitle()!=null && !(newEntry.getTitle().isEmpty()) ? newEntry.getTitle() : old.getTitle());
////            old.setContent(newEntry.getContent()!=null && !newEntry.getContent().isEmpty() ? newEntry.getContent() : old.getContent());
////            journalEntryService.saveEntry(old, username);
////            return new ResponseEntity<>(old,HttpStatus.OK);
////        }
////        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//        return null;
//    }
//
//}
//
//
