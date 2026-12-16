package com.dcl.user;

import java.util.Scanner;

import com.dcl.dao.TicketDao;
import com.dcl.dao.TicketDaoImp;
import com.dcl.dto.Ticket;
import com.dcl.dto.User;

public class AssignTicket {

    public static void assignTicket() {
    	Scanner sc = new Scanner(System.in);
    	Ticket t = new Ticket();
    	User u = new User();
        TicketDao td = new TicketDaoImp();

        System.out.println("Enter ticket id");
        t.setTicketId(sc.nextInt());   
        sc.nextLine();

        System.out.println("Enter developer id");
        u.setUserId(sc.nextInt()); 
        sc.nextLine();
        
      if (td.assignTicket(u.getUserId(),t.getTicketId())) {
            System.out.println("Ticket assigned");
       } else {
            System.out.println("Could not assign (check the ids)");
        }
    }
}
