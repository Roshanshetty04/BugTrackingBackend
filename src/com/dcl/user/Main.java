package com.dcl.user;

import java.util.Scanner;

import com.dcl.dao.TicketDao;
import com.dcl.dao.TicketDaoImp;
import com.dcl.dao.UserDao;
import com.dcl.dao.UserDaoImp;
import com.dcl.dto.Ticket;
import com.dcl.dto.User;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		User u = new User();
		Ticket t = new Ticket();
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

		switch (choice) {

		case 1:
			System.out.println("Enter Name");
			u.setName(sc.next());
			sc.nextLine();

			System.out.println("Email");
			u.setEmail(sc.next());
			sc.nextLine();

			System.out.println("enter you Role (Reporter/Developer/QA/Admin)");
			u.setRole(sc.next().toUpperCase());
			sc.nextLine();

			if (udi.addDao(u)) {
				System.out.println("Welcome " + u.getName());
			} else {
				System.out.println("Unable to Add " + u.getName());
			}
			break;

		case 2:

			System.out.println("Enter title");
			t.setTitle(sc.next());
			sc.nextLine();

			System.out.println("Enter description");
			t.setDescription(sc.nextLine());
			sc.nextLine();

			System.out.println("Enter severity (LOW/MEDIUM/HIGH/CRITICAL)");
			t.setSeverity(sc.nextLine().toUpperCase());

			System.out.println("Enter reported by (user id)");
			t.setReportedBy(sc.nextInt());
			sc.nextLine();

			int id = td.riseTicket(t);
			if (id > 0) {
				System.out.println("Ticket raised with id: " + id);
			} else {
				System.out.println("Failed to raise ticket");
			}
			break;
			
			
		case 3:
			System.out.println("Enter ticket id");
	        t.setTicketId(sc.nextInt());
	        sc.nextLine();

	        System.out.println("Enter developer id");
	        u.setUserId(sc.nextInt());
	        sc.nextLine();
	       
	        if (td.assignTicket(t)) {
	            System.out.println("Ticket assigned");
	        } else {
	            System.out.println("Could not assign (check the ids)");
	        }
			break;
		case 4:
			System.out.println("Enter Ticket id");
			int ticketId = sc.nextInt();
			sc.nextLine();

			System.out.println("Enter New Status (OPEN/IN_PROGRESS/RESOLVED/CLOSED)");
			String status = sc.nextLine().toUpperCase();

			System.out.println("Enter Your user id");
			int userId = sc.nextInt();
			sc.nextLine();
 
			if (td.changeStatus(ticketId, status, userId)) {
				System.out.println("Status updated");
			} else {
				System.out.println("Status not changed");
			}
			break;
			
			
			
		case 5:
			System.out.println("Enter Ticket id");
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
			break;
			
		case 6:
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
			break;
			
		case 7: {
			List<User> users = udi.getAllUsers();
			if (users.isEmpty()) {
				System.out.println("No users yet");
			} else {
				for (User x : users) {
					System.out.println(x);
				}
			}
			break;
			
		case 0:
			System.out.println("Bye");
			sc.close();
			return;
			break;

		default:
			System.out.println("Invalid choice");
		}
		
		

	}


