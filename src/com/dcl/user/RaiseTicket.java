package com.dcl.user;

import java.util.Scanner;

import com.dcl.dao.TicketDaoImp;
import com.dcl.dto.Ticket;


public class RaiseTicket {

    public static void raiseTicket(Scanner sc) {
    	TicketDaoImp td = new TicketDaoImp();
    	 Ticket t = new Ticket();
    	 System.out.println("hi");

        System.out.println("Enter title");
        String title = sc.nextLine();
        t.setTitle(title);
        

        System.out.println("Enter description");
        String description = sc.nextLine();
        t.setDescription(description);

        System.out.println("Enter severity (LOW/MEDIUM/HIGH/CRITICAL)");
        String severity = sc.nextLine();
        t.setSeverity(severity);

        System.out.println("Enter reported by (user id)");
        int reportedBy = sc.nextInt();
        sc.nextLine();
        t.setReportedBy(reportedBy);

       
        int id = td.riseTicket(t);

        if (id > 0) {
            System.out.println("Ticket raised with id " + id);
        } else {
            System.out.println("Failed to raise ticket");
        }

    }
}
