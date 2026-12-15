package com.dcl.user;

import java.util.Scanner;

import com.roshan.bugtracker.dao.UserDao;
import com.roshan.bugtracker.dao.UserDaoImpl;
import com.roshan.bugtracker.dto.User;

public class AddUser {

    public static void addUser(Scanner sc) {
        UserDao ud = new UserDaoImpl();

        System.out.println("Enter name");
        String name = sc.nextLine();

        System.out.println("Enter email");
        String email = sc.nextLine();

        System.out.println("Enter role (REPORTER/DEVELOPER/QA/ADMIN)");
        String role = sc.nextLine().toUpperCase();

        User u = new User(name, email, role);

        if (ud.addUser(u)) {
            System.out.println("User added");
        } else {
            System.out.println("Failed to add user");
        }
    }
}
