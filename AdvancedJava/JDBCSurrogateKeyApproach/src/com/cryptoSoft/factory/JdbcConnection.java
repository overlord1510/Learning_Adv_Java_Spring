package com.cryptoSoft.factory;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JdbcConnection {
	public static Connection getConnection() throws ClassNotFoundException, SQLException {
		Connection connection;
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Driver Loaded");
		String url = "jdbc:mysql://localhost:3306/advancedjava";
		String user = "root";
		String password = "A@arshad123";
		connection = DriverManager.getConnection(url, user, password);
		return connection;
	}
}
