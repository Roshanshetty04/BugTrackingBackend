package com.dcl.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.dcl.connect.Connect;
import com.dcl.dto.User;

public class UserDaoImp implements UserDao {
	Connection con = null;

	public UserDaoImp() {
		con = Connect.getConnect();
	}

	@Override
	public boolean addDao(User u) {
		String Query = "insert into users values(0,?,?,?)";
		int res = 0;
		try {
			PreparedStatement ps = con.prepareStatement(Query);

			ps.setString(1, u.getName());
			ps.setString(2, u.getEmail());
			ps.setString(3, u.getRole());

			res = ps.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}
		if (res > 0) {
			return true;
		} else {
			return false;
		}
	}

	@Override
	public List<User> getAllUsers() {
		String Query = "Select * from users";
		User u=null;
		ArrayList<User> al = new ArrayList<>();

		try {
			PreparedStatement ps = con.prepareStatement(Query);

			ResultSet res = ps.executeQuery();

			while (res.next()) {
				u = new User();
				u.setUserId(res.getInt("user_id"));
				u.setName(res.getString("name"));
				u.setEmail(res.getString("email"));
				u.setRole(res.getString("role"));
				

				al.add(u);
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return al;
	}

}
