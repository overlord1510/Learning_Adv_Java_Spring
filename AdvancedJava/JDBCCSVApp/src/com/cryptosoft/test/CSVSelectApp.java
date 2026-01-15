package com.cryptosoft.test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class CSVSelectApp {

	private static final String SQL_INSERT_QUERY = "INSERT INTO STUDENT.CSV VALUES(?,?,?)";

	public static void main(String[] args) {
		Connection connection = null;
		PreparedStatement preparedStatement = null;

		Scanner s = null;
		try {
			connection = DriverManager
					.getConnection("jdbc:text:///D:\\eclipse\\Aman Programs\\AdvancedJava\\JDBCExcelApp\\src");
			if (connection != null) {
				preparedStatement = connection.prepareStatement(SQL_INSERT_QUERY);
				s = new Scanner(System.in);
			}
			if (preparedStatement != null && s != null) {
				System.out.print("Enter the student number :: ");
				preparedStatement.setInt(1, s.nextInt());

				System.out.print("Enter the student name :: ");
				preparedStatement.setString(2, s.next());

				System.out.print("Enter the student address :: ");
				preparedStatement.setString(3, s.next());

				int rowAffected = preparedStatement.executeUpdate();

				if (rowAffected == 0) {
					System.out.println("Insert Failed");
				} else {
					System.out.println("Inserted");
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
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

}
