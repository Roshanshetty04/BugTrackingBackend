package com.dcl.user;

import java.util.Scanner;

import com.dcl.dao.UserDao;
import com.dcl.dao.UserDaoImp;
import com.dcl.dto.User;

public class AddUser {

    public static void addUser() {
    	Scanner sc= new Scanner(System.in);
        UserDao ud = new UserDaoImp();
        User u = new User();

        System.out.println("Enter name");
        u.setName(sc.next());
        sc.nextLine();

        System.out.println("Enter email");
        u.setEmail(sc.next());
        sc.nextLine();

        System.out.println("Enter role (REPORTER/DEVELOPER/QA/ADMIN)");
        u.setRole(sc.next().toUpperCase());
        sc.nextLine();

        if (ud.addDao(u)) {
            System.out.println("User added");
        } else {
            System.err.println("Failed to add user");
        }
    }
}