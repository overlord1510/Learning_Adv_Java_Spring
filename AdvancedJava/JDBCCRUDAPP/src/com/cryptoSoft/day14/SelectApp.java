package com.cryptoSoft.day14;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SelectApp {

	public static void main(String[] args) {
		Connection connection = null;
		Statement statement = null;
		ResultSet resultSet = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver Loaded");
			String url="jdbc:mysql://localhost:3306/advancedjava";
			String user = "root";
			String password = "A@arshad123";
			connection = DriverManager.getConnection(url, user, password);
			if (connection != null) {
				System.out.println("Connection Established");
				System.out.println("Implementation Class Name of Connection is "+connection.getClass().getName());
				statement = connection.createStatement();
				if (statement != null) {
					System.out.println("Implementation Class Name of Statement is "+statement.getClass().getName());
					String sqlQuery = "Select sId,sName,sAge,sAddress from Student";
					resultSet = statement.executeQuery(sqlQuery);
					if (resultSet != null) {
						System.out.println("Implementation Class Name of ResultSet is "+resultSet.getClass().getName());
						System.out.println("Id\tName\tAge\tAddress");
						while (resultSet.next()) {
							System.out.println(resultSet.getInt("sId") + "\t" + resultSet.getString("sName") + "\t"
									+ resultSet.getInt("sage") + "\t" + resultSet.getString("saddress"));
						}
					}
				}
			}
		} catch (ClassNotFoundException ce) {
			// TODO Auto-generated catch block
			ce.printStackTrace();
		} 
		catch(SQLException se){
			se.printStackTrace();
		}
		catch(Exception e){
			e.printStackTrace();
		}
		finally {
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
