package org.techcoder.service;

import org.techcoder.model.User;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserService {

    private Map<Integer, User> userDB;


    public UserService(){
        userDB = new HashMap<>();
    }

    public User createUser(User userReq) {
        userDB.put(userReq.getId(), userReq);
        return userReq;
    }

    public User getUserById(Integer id) {
        return userDB.getOrDefault(id, null);
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(userDB.values());
    }

    public User updateUser(User existingUser) {
        if (!userDB.containsKey(existingUser.getId())) {
            return null;
        }

        userDB.put(existingUser.getId(), existingUser);
        return existingUser;
    }

    public void deleteUser(User userToDelete) {
        userDB.remove(userToDelete.getId());
    }
}
