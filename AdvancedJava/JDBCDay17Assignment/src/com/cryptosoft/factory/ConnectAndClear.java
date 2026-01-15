package com.cryptosoft.factory;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class ConnectAndClear {
	public static Connection jdbcConnection() throws SQLException {
		Connection connection;
		String url = "jdbc:mysql://localhost:3306/advancedjava";
		String user = "root";
		String pssword = "A@arshad123";
		connection = DriverManager.getConnection(url, user, pssword);
		return connection;
	}

	public static void closeResources(Connection connection, PreparedStatement preparedStatement, ResultSet resultSet,
			Scanner s) {
		if (s != null) {
			s.close();
		}
		if (resultSet != null) {
			try {
				resultSet.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		if (preparedStatement != null) {
			try {
				preparedStatement.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		if (connection != null) {
			try {
				connection.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}
}
