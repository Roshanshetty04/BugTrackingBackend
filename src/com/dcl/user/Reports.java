package com.dcl.user;

import java.util.Scanner;

import com.roshan.bugtracker.dao.TicketDao;
import com.roshan.bugtracker.dao.TicketDaoImpl;

public class Reports {

    public static void reports(Scanner sc) {
        TicketDao td = new TicketDaoImpl();

        System.out.println("1: Open tickets by severity");
        System.out.println("2: Average resolution time");
        System.out.println("Enter report number");
        int r = sc.nextInt();
        sc.nextLine();

        if (r == 1) {
            td.openTicketsBySeverity();
        } else if (r == 2) {
            td.avgResolutionHours();
        } else {
            System.out.println("Invalid choice");
        }
    }
}
