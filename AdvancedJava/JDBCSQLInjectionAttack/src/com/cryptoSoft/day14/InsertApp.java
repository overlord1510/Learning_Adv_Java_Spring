package com.cryptoSoft.day14;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

import com.cryptoSoft.factory.JdbcConnection;

public class InsertApp {

	public static void main(String[] args) {
		Connection connection = null;
		Statement statement = null;
		ResultSet resultSet = null;
		Scanner s = null;
		try {
			connection = JdbcConnection.getConnection();
			if (connection != null) {
				statement = connection.createStatement();
				if (statement != null) {
					s = new Scanner(System.in);
					System.out.print("Enter the username : ");
					String name = s.next();
					System.out.print("Enter the password : ");
					String password = s.next();
					String sqlQuery = "select count(*) from users where name='" + name + "' and password='" + password
							+ "'";
					System.out.println(sqlQuery);
					resultSet = statement.executeQuery(sqlQuery);
					if (resultSet != null) {
						if (resultSet.next()) {
							int rowCount = resultSet.getInt(1);
							if (rowCount == 1)
								System.out.println("VALID USER");
							else
								System.out.println("INVALID USER");
						}
					}
				}
			}
		} catch (ClassNotFoundException ce) {
			ce.printStackTrace();
		} catch (SQLException se) {
			se.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JdbcConnection.closeResources(connection, statement, resultSet, s);
		}
	}
}
