package com.dcl.user;

import java.util.Scanner;

import com.dcl.dto.Ticket;
import com.dcl.dto.User;

public class ChangeStatus {

	public static void changeStatus(Scanner sc) {
		Ticket t = new Ticket();
		User u = new User();

		System.out.println("enter ticketId");
		t.setTicketId(sc.nextInt());

		System.out.println("Enter new status (OPEN/IN_PROGRESS/RESOLVED/CLOSED)");
		t.setStatus(sc.next().toUpperCase());

		System.out.println("Enter your user id");
		u.setUserId(sc.nextInt());
		sc.nextLine();
		
		

	}
}
