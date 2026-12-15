package com.dcl.connect;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connect {
	public static Connection getConnect() {

		String url = "jdbc:mysql://localhost:3306/bug_tracker";
		String user = "root";
		String password = "tiger";

		Connection con = null;
		try {
			// loading database
			Class.forName("com.mysql.cj.jdbc.Driver");
			// estlabishing connection
			con = DriverManager.getConnection(url, user, password);

		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return con;

	}
}
