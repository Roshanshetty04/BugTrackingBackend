package com.dcl.dao;

import java.sql.Connection;
import java.util.List;

import com.dcl.connect.Connect;
import com.dcl.dto.StatusHistory;
import com.dcl.dto.Ticket;

public class TicketDaoImp implements TicketDao {
	
	Connection con = null;

	public TicketDaoImp() {
		con = Connect.getConnect();
	}

	@Override
	public int riseTicket(Ticket t) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public boolean assignTicket(int ticket) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean changeStatus(int ticket) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void openTicketBySeverity() {
		// TODO Auto-generated method stub

	}

	@Override
	public void avgResolutionHours() {
		// TODO Auto-generated method stub

	}

	@Override
	public List<StatusHistory> getHistory(int ticketId) {
		// TODO Auto-generated method stub
		return null;
	}

}
