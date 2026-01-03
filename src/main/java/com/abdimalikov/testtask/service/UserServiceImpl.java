package com.abdimalikov.testtask.service;

import com.abdimalikov.testtask.exception.UserEmailExistingException;
import com.abdimalikov.testtask.exception.UserNotFountException;
import com.abdimalikov.testtask.model.Users;
import com.abdimalikov.testtask.repository.UserRepo;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.hibernate.service.UnknownServiceException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {
    @Autowired
    UserRepo repo;


    @Override
    public Users getUser(long id) {
     if(repo.findById(id).isEmpty()){
         throw new UserNotFountException("There no exist user with id:"+id);
     }

        return repo.findById(id).get();
    }

    @Override
    public List<Users> getAllUsers() {
        return repo.findAll();

    }

    @Override
    public Users AddUser() {
        return null;
    }

    @Override
    public Users saveUser(Users users) {
     if(users.getEmail().equals(repo.findByEmail(users.getEmail()).get().getEmail())) {
         throw new UserEmailExistingException("This email already exist");
     }
        return repo.save(users);
    }

    @Override
    public Users deleteUser(long id) {
        Users user = getUser(id);
        repo.delete(user);
        return user;
    }

    @Override
    public Users updateUser(long id, Users users) {
        Users updatedUsers = getUser(id);
        updatedUsers.setName(users.getName());
        updatedUsers.setSurname(users.getSurname());
        updatedUsers.setEmail(users.getEmail());
        updatedUsers.setUrlImage(users.getUrlImage());
        updatedUsers.setStatus(users.getStatus());
        // updatedUsers.setId(users.getId());
        repo.save(updatedUsers);

        return updatedUsers;
    }

    @Override
    public Map<String, String> updateUserStatus(long userId) {
        Users user = getUser(userId);
        Map<String, String> responseUpdate = new HashMap<>();
        responseUpdate.put("id", String.valueOf(user.getId()));
        responseUpdate.put("previous status", user.getStatus());
        if (user.getStatus().equalsIgnoreCase("online")) {
            user.setStatus("offline");
            responseUpdate.put("current status", user.getStatus());
        } else {
            user.setStatus("online");
            responseUpdate.put("current status", user.getStatus());
        }
        repo.save(user);
        return responseUpdate;
    }
}
