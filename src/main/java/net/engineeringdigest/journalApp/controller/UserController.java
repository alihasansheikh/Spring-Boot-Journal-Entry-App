package net.engineeringdigest.journalApp.controller;


import lombok.extern.slf4j.Slf4j;
import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/user") //inke functions(enpoints) pr koi path nhi diya toh get ki call pr get wala aur post ki call pr post wala chalega
public class UserController {

    @Autowired
    UserService userService;







//    @PutMapping("{id}") //This function is made based on user id
//    public ResponseEntity<?> updateUser(@PathVariable ObjectId id, @RequestBody User user){
//        User old= userService.getById(id).orElse(null);
//        if (old!=null){
//            old.setUsername(user.getUsername()!=null && !user.getUsername().isEmpty() ? user.getUsername() : old.getUsername());
//            old.setPassword(user.getPassword()!=null && !user.getPassword().isEmpty() ? user.getPassword() : old.getPassword());
//            userService.saveEntry(old);
//            return new ResponseEntity(HttpStatus.OK);
//        }
//        return new ResponseEntity(HttpStatus.NOT_FOUND);
//    }


    @PutMapping
    public ResponseEntity<?> updateUser(@RequestBody User user){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User old= userService.findByUsername(username);
            old.setUsername(user.getUsername());
            old.setPassword(user.getPassword());
            userService.saveNewEntry(old);
            return new ResponseEntity(HttpStatus.OK);

    }

    @DeleteMapping
    public ResponseEntity<?> delUser(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        userService.delByID(userService.findByUsername(username).getId());
        return new ResponseEntity(HttpStatus.OK);
    }



//    @DeleteMapping("{id}") ///deleting by id
//    public ResponseEntity<?> delUser(@PathVariable  ObjectId id){
//        if (userService.getById(id).orElse(null)!=null){
//            userService.delByID(id);
//            return new ResponseEntity(HttpStatus.NO_CONTENT);
//        }
//        return new ResponseEntity(HttpStatus.NOT_FOUND);
//    }










    }


