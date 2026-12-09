package com.example.velorent.database.model;

import java.util.ArrayList;
import java.util.List;

public class UserData {

    private static User createUser(
        Long userId,
        String username,
        String password,
        String phoneNumber
    ) {
        User user = new User();

        user.setUserId(userId);
        user.setUsername(username);
        user.setPassword(password);
        user.setPhoneNumber(phoneNumber);

        return user;
    }

    public List<User> getUsers(){
        List<User> users = new ArrayList<>();

        users.add(createUser(1L, "toni", "toni123", "081234567801"));
        users.add(createUser(2L, "andrew", "andrew123", "081234567802"));
        users.add(createUser(3L, "jessica", "jessica123", "081234567803"));
        users.add(createUser(4L, "michael", "michael123", "081234567804"));
        users.add(createUser(5L, "sarah", "sarah123", "081234567805"));
        users.add(createUser(6L, "william", "william123", "081234567806"));
        users.add(createUser(7L, "olivia", "olivia123", "081234567807"));
        users.add(createUser(8L, "daniel", "daniel123", "081234567808"));
        users.add(createUser(9L, "emily", "emily123", "081234567809"));
        users.add(createUser(10L, "james", "james123", "081234567810"));

        return users;
    }
}
