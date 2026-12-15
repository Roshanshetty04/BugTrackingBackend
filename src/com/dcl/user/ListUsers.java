package com.dcl.user;

import java.util.List;

import com.roshan.bugtracker.dao.UserDao;
import com.roshan.bugtracker.dao.UserDaoImpl;
import com.roshan.bugtracker.dto.User;

public class ListUsers {

    public static void listUsers() {
        UserDao ud = new UserDaoImpl();
        List<User> users = ud.getAllUsers();

        if (users.isEmpty()) {
            System.out.println("No users yet");
        } else {
            for (User u : users) {
                System.out.println(u);
            }
        }
    }
}
