package com.dcl.user;

import java.util.Scanner;

import com.roshan.bugtracker.dao.TicketDao;
import com.roshan.bugtracker.dao.TicketDaoImpl;
import com.roshan.bugtracker.dto.Ticket;

public class RaiseTicket {

    public static void raiseTicket(Scanner sc) {
        TicketDao td = new TicketDaoImpl();

        System.out.println("Enter title");
        String title = sc.nextLine();

        System.out.println("Enter description");
        String description = sc.nextLine();

        System.out.println("Enter severity (LOW/MEDIUM/HIGH/CRITICAL)");
        String severity = sc.nextLine().toUpperCase();

        System.out.println("Enter reported by (user id)");
        int reportedBy = sc.nextInt();
        sc.nextLine();

        Ticket t = new Ticket(title, description, severity, reportedBy);
        int id = td.raiseTicket(t);

        if (id > 0) {
            System.out.println("Ticket raised with id " + id);
        } else {
            System.out.println("Failed to raise ticket");
        }
    }
}
