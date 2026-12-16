package com.dcl.dao;

import java.util.List;

import com.dcl.dto.StatusHistory;
import com.dcl.dto.Ticket;

public interface TicketDao {
	
	int riseTicket(Ticket t);

	boolean assignTicket(int ticket, int developerId);

	boolean changeStatus(int ticketId, String Status, int UserId);

	void openTicketBySeverity();

	double avgResolutionHours();

	List<StatusHistory> getHistory(int ticketId);



}
