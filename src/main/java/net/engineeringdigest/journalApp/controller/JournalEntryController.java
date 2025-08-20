//package net.engineeringdigest.journalApp.controller;
//
//
//import net.engineeringdigest.journalApp.entity.JournalEntry;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
//@RestController
//@RequestMapping("/_journal") //inke functions(enpoints) pr koi path nhi diya toh get ki call pr get wala aur post ki call pr post wala chalega
//public class JournalEntryController {
//
//    private Map<String, JournalEntry> journalEntries= new HashMap<>();
//
//    @GetMapping //without path same type of request ke do endpoints nhi ban skte
//    public List<JournalEntry> getAll(){
//        return new ArrayList<>(journalEntries.values());
//    }
//
//
////    @PostMapping
////    public boolean createEntry(@RequestBody JournalEntry je){
////            journalEntries.put(je.getId(),je);
////            return true;
////    }
//
//    @GetMapping("/id/{id}")
//    public JournalEntry getById(@PathVariable Long id){
//        return journalEntries.get(id);
//    }
//
//
//    @DeleteMapping("/id/{id}")
//    public JournalEntry delById(@PathVariable Long id){
//        return journalEntries.remove(id);
//    }
//
//    @PutMapping("{id}")
//    public JournalEntry updateByID(@PathVariable String id,@RequestBody JournalEntry je){
//        return journalEntries.put(id,je);
//
//    }
//
//    @PutMapping("/change-title/{id}")
//    public void updateByID_title(@PathVariable String id,@RequestParam String title){
//        JournalEntry j=journalEntries.get(id);
//        if (j!=null){
//        j.setTitle(title);
//        journalEntries.put(id,j);
//        }
//    }
//}
//
//
