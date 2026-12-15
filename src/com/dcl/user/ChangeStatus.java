package com.dcl.user;

import java.util.Scanner;

import com.roshan.bugtracker.dao.TicketDao;
import com.roshan.bugtracker.dao.TicketDaoImpl;

public class ChangeStatus {

    public static void changeStatus(Scanner sc) {
        TicketDao td = new TicketDaoImpl();

        System.out.println("Enter ticket id");
        int ticketId = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter new status (OPEN/IN_PROGRESS/RESOLVED/CLOSED)");
        String status = sc.nextLine().toUpperCase();

        System.out.println("Enter your user id");
        int userId = sc.nextInt();
        sc.nextLine();

        if (td.changeStatus(ticketId, status, userId)) {
            System.out.println("Status updated");
        } else {
            System.out.println("Status not changed");
        }
    }
}
