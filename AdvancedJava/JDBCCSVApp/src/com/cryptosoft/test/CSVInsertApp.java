package com.cryptosoft.test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class CSVInsertApp {

	private static final String SQL_SELECT_QUERY = "select * from Data.csv";

	public static void main(String[] args) {
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		ResultSet resultSet = null;

		Scanner s = null;
		try {
			connection = DriverManager
					.getConnection("jdbc:text:///D:\\eclipse\\Aman Programs\\AdvancedJava\\JDBCExcelApp\\src");
			if (connection != null) {
				preparedStatement = connection.prepareStatement(SQL_SELECT_QUERY);
				s = new Scanner(System.in);
			}
			if (preparedStatement != null && s != null) {
				resultSet = preparedStatement.executeQuery();
			}
			if (resultSet != null) {
				while (resultSet.next()) {
					System.out.println(
							resultSet.getString(1) + "\t" + resultSet.getString(2) + "\t" + resultSet.getString(3));
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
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

}
