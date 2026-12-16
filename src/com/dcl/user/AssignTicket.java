package com.dcl.user;

import java.util.Scanner;

import com.dcl.dao.TicketDao;
import com.dcl.dao.TicketDaoImp;
import com.dcl.dto.Ticket;
import com.dcl.dto.User;

public class AssignTicket {

    public static void assignTicket(int ticket) {
    	Scanner sc = new Scanner(System.in);
    	User u = new User();
        Ticket t = new Ticket();
        TicketDao td = new TicketDaoImp();

        System.out.println("Enter ticket id");
        ticket =sc.nextInt();   
        sc.nextLine();

        System.out.println("Enter developer id");
        u.setUserId(sc.nextInt()); 
        sc.nextLine();
        
       
      if (td.assignTicket(ticket)) {
            System.out.println("Ticket assigned");
       } else {
            System.out.println("Could not assign (check the ids)");
        }
    }
}
