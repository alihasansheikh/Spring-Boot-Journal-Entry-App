package net.engineeringdigest.journalApp.controller;


import net.engineeringdigest.journalApp.entity.JournalEntry;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/journal") //inke functions(enpoints) pr koi path nhi diya toh get ki call pr get wala aur post ki call pr post wala chalega
public class JournalEntryControllerV2 {


    @GetMapping //without path same type of request ke do endpoints nhi ban skte
    public List<JournalEntry> getAll(){
        return null;
    }


    @PostMapping
    public boolean createEntry(@RequestBody JournalEntry je){
            return true;
    }

    @GetMapping("/id/{id}")
    public JournalEntry getById(@PathVariable Long id){
        return null;
    }


    @DeleteMapping("/id/{id}")
    public JournalEntry delById(@PathVariable Long id){
        return null;
    }

    @PutMapping("{id}")
    public JournalEntry updateByID(@PathVariable Long id,@RequestBody JournalEntry je){
        return null;

    }

    @PutMapping("/change-title/{id}")
    public void updateByID_title(@PathVariable Long id,@RequestParam String title){

    }
}


