package com.dcl.dao;

import java.util.List;

import com.dcl.dto.User;

public interface UserDao {

	public boolean addDao(User u);

	List<User> getAllUsers();
}
