package com.cryptoSoft.day14;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.cryptoSoft.factory.JdbcConnection;

public class InsertApp {

	public static void main(String[] args) {
		Connection connection = null;
		Statement statement = null;
		ResultSet resultSet = null;
		try {
			connection = JdbcConnection.getConnection();
			if (connection != null) {
				System.out.println("Connection Established");
				System.out.println("Implementation Class Name of Connection is " + connection.getClass().getName());
				statement = connection.createStatement();
				if (statement != null) {
					System.out.println("Implementation Class Name of Statement is " + statement.getClass().getName());
					String name="Kamran";
					int age=21;
					String address="Kulti";
					String sqlQuery = "insert into student(sname,sage,saddress) values('"+name+"',"+age+",'"+address+"')";
					System.out.println(sqlQuery);
					int rowAffected = statement.executeUpdate(sqlQuery);
					if (rowAffected!=0) {
						System.out.println("No. of row Affected : "+rowAffected);
					} else {
						System.out.println("Insert Failed");
					}
				}
			}
		} catch (ClassNotFoundException ce) {
			// TODO Auto-generated catch block
			ce.printStackTrace();
		} catch (SQLException se) {
			se.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (resultSet != null) {
				try {
					resultSet.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if (statement != null) {
				try {
					statement.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if (connection != null) {
				try {
					connection.close();
					System.out.println("Connection terminated");
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
	}
}
