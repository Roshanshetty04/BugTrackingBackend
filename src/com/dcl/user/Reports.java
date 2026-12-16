package com.dcl.user;

import java.util.Scanner;

import com.dcl.dao.TicketDao;
import com.dcl.dao.TicketDaoImp;



public class Reports {

    public static void reports(Scanner sc) {
    	TicketDao td = new TicketDaoImp();

        System.out.println("1: Open tickets by severity");
        System.out.println("2: Average resolution time");
        System.out.println("Enter report number");
        int r = sc.nextInt();
        sc.nextLine();

        if (r == 1) {
            td.openTicketBySeverity();
        } else if (r == 2) {
            td.avgResolutionHours();
        } else {
            System.out.println("Invalid choice");
        }
    }
}
