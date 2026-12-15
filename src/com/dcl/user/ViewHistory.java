package com.dcl.user;

import java.util.List;
import java.util.Scanner;

import com.roshan.bugtracker.dao.TicketDao;
import com.roshan.bugtracker.dao.TicketDaoImpl;
import com.roshan.bugtracker.dto.StatusHistory;

public class ViewHistory {

    public static void viewHistory(Scanner sc) {
        TicketDao td = new TicketDaoImpl();

        System.out.println("Enter ticket id");
        int ticketId = sc.nextInt();
        sc.nextLine();

        List<StatusHistory> list = td.getHistory(ticketId);

        if (list.isEmpty()) {
            System.out.println("No history found for ticket " + ticketId);
        } else {
            for (StatusHistory h : list) {
                System.out.println(h);
            }
        }
    }
}
