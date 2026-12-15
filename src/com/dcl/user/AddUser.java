package com.dcl.user;

import java.util.Scanner;

import com.dcl.user.*;
import com.dcl.dao.*;
import com.dcl.dto.*;

public class AddUser {

    public static void addUser(Scanner sc) {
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

        if (ud.addUser(u)) {
            System.out.println("User added");
        } else {
            System.out.println("Failed to add user");
        }
    }
}