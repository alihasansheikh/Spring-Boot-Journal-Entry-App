//package net.engineeringdigest.journalApp.controller;
////This class updates v2 by adding user and journal relationship
//
//import net.engineeringdigest.journalApp.entity.JournalEntry;
//import net.engineeringdigest.journalApp.entity.User;
//import net.engineeringdigest.journalApp.service.JournalEntryService;
//import net.engineeringdigest.journalApp.service.UserService;
//import org.bson.types.ObjectId;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.transaction.annotation.Transactional;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//import java.util.Optional;
//
//@RestController
//@RequestMapping("/journal1") //inke functions(enpoints) pr koi path nhi diya toh get ki call pr get wala aur post ki call pr post wala chalega
//public class JournalEntryControllerV3 {
//
//    @Autowired
//    private JournalEntryService journalEntryService;
//
//    @Autowired
//    private UserService userService;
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
//    @GetMapping("{username}") //without path same type of request ke do endpoints nhi ban skte
//    public ResponseEntity<List<JournalEntry>> getAllJournalEntriesOfUser(@PathVariable String username){
//        User user = userService.findByUsername(username);
//        List<JournalEntry> jel = user.getJournalEntries();
//        if (jel!=null && !jel.isEmpty()){
//            return new ResponseEntity<>(jel,HttpStatus.OK);
//        }
//        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//    }
//
//
//    @PostMapping("{username}")
//    public ResponseEntity<JournalEntry> createEntry(@PathVariable String username,@RequestBody JournalEntry je){
//            try {
//                journalEntryService.saveEntry(je, username);
//                return new ResponseEntity<>(je,HttpStatus.OK);
//            }
//            catch (Exception e){
//                return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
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
//    @DeleteMapping("{username}/{id}")
//    public ResponseEntity<?> delById(@PathVariable ObjectId id,@PathVariable String username){
//        journalEntryService.delByID(id,username);
//        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
//    }
//
//    @PutMapping("{username}/{id}")
//    public ResponseEntity<?> updateByID(@PathVariable ObjectId id,@PathVariable String username,@RequestBody JournalEntry newEntry){
//        JournalEntry old=journalEntryService.getById(id).orElse(null);
//        if(old!=null){
//            old.setTitle(newEntry.getTitle()!=null && !(newEntry.getTitle().isEmpty()) ? newEntry.getTitle() : old.getTitle());
//            old.setContent(newEntry.getContent()!=null && !newEntry.getContent().isEmpty() ? newEntry.getContent() : old.getContent());
//            journalEntryService.saveEntry(old);
////            User user=userService.findByUsername(username);
////            user.getJournalEntries().removeIf(x-> x.getId()==id);
////            userService.saveEntry(user);
////            //No need to do the upper three lines of code cause sprinf @DBRef annotation automatically updates the journal entry in user also cause it stores the refernce of orignal journalEntry entity
//            return new ResponseEntity<>(old,HttpStatus.OK);
//        }
//        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//    }
//
//}
//
//
