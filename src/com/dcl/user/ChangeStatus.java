package com.dcl.user;

import java.util.Scanner;

import com.dcl.dao.TicketDao;
import com.dcl.dao.TicketDaoImp;
import com.dcl.dto.Ticket;
import com.dcl.dto.User;

public class ChangeStatus {

	public static void changeStatus(Scanner sc) {
		Ticket t = new Ticket();
		TicketDao td = new TicketDaoImp();
		User u = new User();

		System.out.println("enter ticketId");
		t.setTicketId(sc.nextInt());

		System.out.println("Enter new status (OPEN/IN_PROGRESS/RESOLVED/CLOSED)");
		t.setStatus(sc.next().toUpperCase());

		System.out.println("Enter your user id");
		u.setUserId(sc.nextInt());
		sc.nextLine();
		
		if (td.changeStatus(t.getTicketId(), t.getStatus(), u.getUserId())) {
            System.out.println("Status updated");
        } else {
            System.out.println("Status not changed");
        }


	}
}
