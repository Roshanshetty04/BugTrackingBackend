package com.dcl.dao;

import java.util.List;

import com.dcl.dto.StatusHistory;
import com.dcl.dto.Ticket;

public interface TicketDao {
	int riseTicket(Ticket t);

	boolean assignTicket(int ticket);

	boolean changeStatus(int ticket);

	void openTicketBySeverity();

	void avgResolutionHours();

	List<StatusHistory> getHistory(int ticketId);

	
}
