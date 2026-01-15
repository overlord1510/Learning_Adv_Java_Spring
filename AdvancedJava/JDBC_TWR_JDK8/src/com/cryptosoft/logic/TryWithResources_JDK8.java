package com.cryptosoft.logic;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class TryWithResources_JDK8 {
	/*
	 * JDK 9 onwards we can do this way
	 * Connection connection = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE","System","A@arshad123")
	 * try (connection) {
			if(connection!=null){
			Statement statement = connection.createStatement()
			try (statement) {
			ResultSet resultSet = statement.executeQuery("select empname,job,salary from employee")
				try (resultSet) {
					if (resultSet != null) {
						while(resultSet.next()) {
							System.out.println(resultSet.getString(1)+"\t"+resultSet.getString(2)+"\t\t"+resultSet.getString(3));
						}
					}
				}
			}
		}
		} catch (SQLException e) {
			e.printStackTrace();
		}*/
	public static void main(String[] args) {
		try (Connection connection = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE","System","A@arshad123")) {
			if(connection!=null)
			try (Statement statement = connection.createStatement()) {
				try (ResultSet resultSet = statement.executeQuery("select empname,job,salary from employee")) {
					if (resultSet != null) {
						while(resultSet.next()) {
							System.out.println(resultSet.getString(1)+"\t"+resultSet.getString(2)+"\t\t"+resultSet.getString(3));
						}
					}
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

}
