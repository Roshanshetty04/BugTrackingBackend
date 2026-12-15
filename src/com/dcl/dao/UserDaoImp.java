package com.dcl.dao;

import java.sql.Connection;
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
		String Query= "insert into user values(0,?,?,?)";
		con.
		return false;
	}

	@Override
	public List<User> getAllUsers() {
		// TODO Auto-generated method stub
		return null;
	}

}
