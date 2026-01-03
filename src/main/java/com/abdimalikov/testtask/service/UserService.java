package com.abdimalikov.testtask.service;

import com.abdimalikov.testtask.model.Users;

import java.util.List;
import java.util.Map;

public interface UserService {
    public Users getUser(long id);
    public List<Users> getAllUsers();
    public Users AddUser();

    Users saveUser(Users users);
    Users deleteUser(long id);

    Users updateUser(long id,Users users);

    Map<String, String> updateUserStatus(long userId);
}
