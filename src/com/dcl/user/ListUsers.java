package com.dcl.user;

import java.util.List;

import com.dcl.dao.UserDao;
import com.dcl.dao.UserDaoImp;
import com.dcl.dto.User;

public class ListUsers {

	public static void listUsers() {
			UserDao us = new UserDaoImp();
			User u = new User();
			List<User> li =us.getAllUsers();
			for(User u1:li) {
				System.out.println(u1);
			}
		}
	}

