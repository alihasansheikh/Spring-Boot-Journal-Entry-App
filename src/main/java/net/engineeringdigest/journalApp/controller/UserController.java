package net.engineeringdigest.journalApp.controller;


import lombok.extern.slf4j.Slf4j;
import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Slf4j
@RestController
@RequestMapping("/user") //inke functions(enpoints) pr koi path nhi diya toh get ki call pr get wala aur post ki call pr post wala chalega
public class UserController {

    @Autowired
    UserService userService;

    @GetMapping
    public ResponseEntity<List<User>>  getAll(){
        List<User> ul=userService.getAll();
        if (ul!=null && !ul.isEmpty()) return  new ResponseEntity(ul,HttpStatus.OK);
        return new ResponseEntity(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/{username}")
    public ResponseEntity<?> getByUsername(@PathVariable String username,@RequestBody User user){
        User userNew=userService.findByUsername(username);
        if (userNew!=null){
            return new ResponseEntity(userNew,HttpStatus.OK);
        }
        return new ResponseEntity(HttpStatus.NOT_FOUND);
    }

    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody User user){
        try {
            userService.saveEntry(user);
            return new ResponseEntity(HttpStatus.CREATED);
        }
        catch (Exception e){
            log.error(String.valueOf(e));
            return new ResponseEntity(HttpStatus.BAD_REQUEST);
        }
    }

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


    @PutMapping("{username}") //This function is made based on username
    public ResponseEntity<?> updateUser(@PathVariable String username,@RequestBody User user){
        User old= userService.findByUsername(username);
        if (old!=null){
            old.setUsername(user.getUsername());
            old.setPassword(user.getPassword());
            userService.saveEntry(old);
            return new ResponseEntity(HttpStatus.OK);
        }
        return new ResponseEntity(HttpStatus.NOT_FOUND);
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


