package com.dcl.user;

import java.util.Scanner;

import com.dcl.dao.TicketDao;
import com.dcl.dao.TicketDaoImp;
import com.dcl.dao.UserDao;
import com.dcl.dao.UserDaoImp;
import com.dcl.dto.User;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		User u = new User();
		TicketDao td = new TicketDaoImp();
		UserDao udi = new UserDaoImp();
		System.out.println("1: Add User");
		System.out.println("2: Rise Ticket");
		System.out.println("3: Assign Ticket");
		System.out.println("4: Change Status");
		System.out.println("5: view Ticket History");
		System.out.println("6: Reports");
		System.out.println("0: Exit");
		int choice = sc.nextInt();
		sc.nextLine();
		
		switch(choice) {
		
		case 1:
			System.out.println("Enter Name");
			u.setName(sc.next());
			System.out.println("Email");
			u.setEmail(sc.next());
			System.out.println("enter you Role (Reporter/Developer/QA/Admin)");
			u.setRole(sc.next());
			
			break;
		case 2:
			td.riseTicket(null);
			break;
		case 3:
			td.assignTicket(choice);
			break;
		case 4:
			td.changeStatus(choice);
			break;
		case 5:
			td.getHistory(choice);
			break;
		case 6:
			
		}
		
		

	}

}
