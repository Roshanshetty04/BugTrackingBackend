package com.dcl.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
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

		int id = 0;

		String query = "INSERT INTO tickets (title, description, severity, status, reported_by) VALUES (?, ?, ?, ?, ?)";

		try {
			PreparedStatement ps = con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);

			ps.setString(1, t.getTitle());
			ps.setString(2, t.getDescription());
			ps.setString(3, t.getSeverity());
			ps.setString(4, "OPEN");
			ps.setInt(5, t.getReportedBy());

			int rows = ps.executeUpdate();

			if (rows > 0) {

				ResultSet rs = ps.getGeneratedKeys();

				if (rs.next()) {
					id = rs.getInt(1);
				}
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return id;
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
	public boolean changeStatus(int ticketId, String newStatus, int UserId) {
		String Query1 = "SELECT status FROM tickets WHERE ticket_id = ?";
		String Query2 = "UPDATE tickets SET status = ?, resolved_at = ? WHERE ticket_id = ?";
		String Query3 = "UPDATE tickets SET status = ? WHERE ticket_id = ?";
		String Query4 = "INSERT INTO status_history (ticket_id, old_status, new_status, changed_by) VALUES (?, ?, ?, ?)";
		// 1.read old Status
		try {
			PreparedStatement ps = con.prepareStatement(Query1);
			ps.setInt(1, ticketId);

			ResultSet rs = ps.executeQuery();

			if (!rs.next()) {
				System.out.println("TicketId " + ticketId + " not found");
				return false;
			}
			String oldStatus = rs.getString("status");

			// 2. update the ticket(also save the time if it is resolved)

			PreparedStatement ps = null;
			if (newStatus.equals("RESOLVED")) {
				ps = con.prepareStatement(Query2);
				ps.setString(1, newStatus);
				ps.setTimestamp(2, new Timestamp(System.currentTimeMillis()));
				ps.setInt(3, ticketId);
			} else {
				ps = con.prepareStatement(Query3);
				ps.setString(1, newStatus);
				ps.setInt(2, ticketId);
			}
			ps.executeUpdate();

			// 3.save the changes in status_histiory
			PreparedStatement ps3 = con.prepareStatement(Query4);
			StatusHistory sh = new StatusHistory();
			ps3.setInt(1, ticketId);
			ps3.setString(2, oldStatus);
			ps3.setString(3, newStatus);
			ps3.setInt(4, sh.getChangedBy());
			ps3.executeUpdate();

			return true;
		} catch (SQLException e) {
			System.out.println("Could not change status: " + e.getMessage());
			return false;
		} finally {
			try {

				con.close();
			} catch (SQLException e) {

				e.printStackTrace();
			}
		}
	}

	@Override
	public void openTicketBySeverity() {
		String query = "SELECT severity, status, COUNT(*) " + "FROM tickets GROUP BY severity, status";

		try {
			PreparedStatement ps = con.prepareStatement(query);

			ResultSet rs = ps.executeQuery();

			System.out.println("Severity  \t  Status     \t    Count");

			while (rs.next()) {

				String severity = rs.getString(1);
				String status = rs.getString(2);
				int count = rs.getInt(3);

				System.out.println(severity + " \t\t" + status + "\t\t" + count);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}


	@Override
	public double avgResolutionHours() {
		String sql = "SELECT AVG(TIMESTAMPDIFF(HOUR, created_at, resolved_at)) "
				+ "FROM tickets WHERE status = 'RESOLVED'";

		try {
			PreparedStatement ps = con.prepareStatement(sql);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				double hours = rs.getDouble(1);

				System.out.println("Average Resolution Time: " + hours + " hours");

				return hours;
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return 0;

	}

	@Override
	public List<StatusHistory> getHistory(int ticketId) {
		String query = "SELECT * FROM status_history where ticket_id=?";
		ResultSet rs = null;
		PreparedStatement ps = null;
		List<StatusHistory> list = new ArrayList<>();
		try {
			ps = con.prepareStatement(query);
			ps.setInt(1, ticketId);
			rs = ps.executeQuery();
			while (rs.next()) {
				StatusHistory h = new StatusHistory();
				h.setTicketId(rs.getInt("ticket_id"));
				h.setOldStatus(rs.getString("old_Status"));
				h.setNewStatus(rs.getString("new_status"));
				h.setChangedBy(rs.getInt("changed_by"));
				h.setChangedAt(rs.getTimestamp("changed_at"));
				list.add(h);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return list;
	}

}
