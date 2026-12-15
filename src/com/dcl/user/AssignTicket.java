package com.dcl.user;

import java.util.Scanner;

import com.dcl.dto.Ticket;

public class AssignTicket {

    public static void assignTicket(Scanner sc) {
        Ticket td = new Ticket();

        System.out.println("Enter ticket id");
        int ticketId = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter developer id");
        int developerId = sc.nextInt();
        sc.nextLine();

        if (td.assignTicket(ticketId, developerId)) {
            System.out.println("Ticket assigned");
        } else {
            System.out.println("Could not assign (check the ids)");
        }
    }
}
