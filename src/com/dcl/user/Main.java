package com.dcl.user;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        while (true) {
            System.out.println("\n===== Bug Tracker =====");
            System.out.println("1: Add user");
            System.out.println("2: Raise ticket");
            System.out.println("3: Assign ticket");
            System.out.println("4: Change status");
            System.out.println("5: View ticket history");
            System.out.println("6: Reports");
            System.out.println("7: List all users");
            System.out.println("0: Exit");
            System.out.println("Enter choice");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                AddUser.addUser();
            } else if (choice == 2) {
                RaiseTicket.raiseTicket(sc);
            } else if (choice == 3) {
                AssignTicket.assignTicket();
            } else if (choice == 4) {
                ChangeStatus.changeStatus(sc);
            } else if (choice == 5) {
                ViewHistory.viewHistory(sc);
            } else if (choice == 6) {
                Reports.reports(sc);
            } else if (choice == 7) {
                ListUsers.listUsers();
            } else if (choice == 0) {
                System.out.println("Bye");
                break;
            } else {
                System.err.println("Invalid choice");
            }
           sc.nextLine();
           System.out.println("enter");
           System.out.println("enter");
        }
        sc.close();
    }
}
