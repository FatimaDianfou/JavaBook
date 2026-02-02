package com.fatimadiallo.user;

import java.util.UUID;

public class UserService {

    private final UserDao userDao;

    public UserService(UserDao userDao) {
        this.userDao = userDao;
    }


    public void displayAllUsers() {
        System.out.println("=== Liste des utilisateurs ===");
        for (User user : userDao.getUsers()) {
            System.out.println("ID: " + user.getId() + " | Nom: " + user.getName());
        }
    }

    public User findUserById(UUID id) {
        for (User user : userDao.getUsers()) {
            if (user.getId().equals(id)) {
                return user;
            }
        }
        return null;
    }
}
