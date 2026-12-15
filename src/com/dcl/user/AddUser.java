package com.dcl.user;

import java.util.Scanner;

import com.roshan.bugtracker.dao.UserDao;
import com.roshan.bugtracker.dao.UserDaoImpl;
import com.roshan.bugtracker.dto.User;

public class AddUser {

    public static void addUser() {
    	Scanner sc = new Scanner(System.in);
    
        System.out.println("Enter name");

        System.out.println("Enter email");
        String email = sc.nextLine();

        System.out.println("Enter role (REPORTER/DEVELOPER/QA/ADMIN)");
        String role = sc.nextLine().toUpperCase();

  

        //if () {
            System.out.println("User added");
       // } else {
            System.out.println("Failed to add user");
        }
    }
//}
