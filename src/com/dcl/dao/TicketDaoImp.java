package com.dcl.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

import com.dcl.connect.Connect;
import com.dcl.dto.StatusHistory;
import com.dcl.dto.Ticket;
import com.dcl.dto.User;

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
	public boolean assignTicket(int ticket, int developerId) {
		User u = new User();
		String query = "UPDATE tickets SET assigned_to = ? WHERE ticket_id = ?";
		int res = 0;
		try {
			PreparedStatement ps = con.prepareStatement(query);

			ps.setInt(2, ticket);
			ps.setInt(1, developerId);

			res = ps.executeUpdate();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if (res > 0) {
			return true;
		} else {
			return false;
		}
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
