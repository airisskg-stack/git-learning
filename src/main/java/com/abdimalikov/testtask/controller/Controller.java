package com.abdimalikov.testtask.controller;

import com.abdimalikov.testtask.model.Users;
import com.abdimalikov.testtask.service.UserService;
import com.abdimalikov.testtask.service.UserServiceImpl;
import lombok.AllArgsConstructor;
import org.slf4j.ILoggerFactory;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@AllArgsConstructor
@RestController
@RequestMapping("/user")
public class Controller {

       @Autowired
   UserService userService;



    @GetMapping("/get/{UserId}")
    public Users getUser(@PathVariable Long UserId){

        return userService.getUser(UserId);
    }
    @GetMapping("/getAll")
    public List<Users> getAll(){

        return userService.getAllUsers();
    }

    @PostMapping("/save")
    public Users saveUser(@RequestBody Users users){
        return userService.saveUser(users);
    }

    @DeleteMapping("/delete/{id}")
    public Users deleteUser(@PathVariable long id){
       Users deletedUser = userService.deleteUser(id);
        return deletedUser;
    }
    @PutMapping("/update/{id}")
    public Users updateUser(@PathVariable long id, @RequestBody Users users){
        return userService.updateUser(id,users);

    }
    @PutMapping("/updateStatus/{userId}")
    public Map<String ,String> updateUserStatus(@PathVariable long userId){
        return userService.updateUserStatus(userId);
    }

}
