package com.cryptosoft.logic;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Properties;

public class Result_SetApp {

	private static final String SQL_SELECT_QUERY = "SELECT EMPNO,EMPNAME,JOB,SALARY FROM EMPLOYEE";
	private static String URL, USER, PASSWORD;
	private static String PATH = "D:\\eclipse\\Aman Programs\\AdvancedJava\\JDBCResultSetApp\\src\\com\\cryptosoft\\cfg\\jdbc.properties";

	public static void main(String[] args) {
		Properties properties = null;
		try (FileInputStream fileInputStream = new FileInputStream(PATH)) {
			if (fileInputStream != null) {
				properties = new Properties();
			}
			if (properties != null) {
				properties.load(fileInputStream);
				URL = properties.getProperty("jdbc.url");
				USER = properties.getProperty("jdbc.user");
				PASSWORD = properties.getProperty("jdbc.password");
			}
		} catch (IOException e1) {
			e1.printStackTrace();
		}
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		ResultSet resultSet = null;
		try {
			connection = DriverManager.getConnection(URL, USER, PASSWORD);
			if (connection != null) {
				preparedStatement = connection.prepareStatement(SQL_SELECT_QUERY, ResultSet.TYPE_SCROLL_SENSITIVE,
						ResultSet.CONCUR_UPDATABLE);
			}
			if (preparedStatement != null) {
				resultSet = preparedStatement.executeQuery();
			}
			System.out.println("Forward ResultSet");
			if (resultSet != null) {
				while (resultSet.next()) {
					System.out.println(resultSet.getString(1) + " " + resultSet.getString(2) + " "
							+ resultSet.getString(3) + " " + resultSet.getString(4));
				}
				System.out.println("\nBackward ResultSet");
				while (resultSet.previous()) {
					System.out.println(resultSet.getString(1) + " " + resultSet.getString(2) + " "
							+ resultSet.getString(3) + " " + resultSet.getString(4));
				}
				System.out.println("\nFirst Row");
				resultSet.first();
				System.out.println(resultSet.getString(1) + " " + resultSet.getString(2) + " " + resultSet.getString(3)
						+ " " + resultSet.getString(4));

				System.out.println("\nLast Row");
				resultSet.last();
				System.out.println(resultSet.getString(1) + " " + resultSet.getString(2) + " " + resultSet.getString(3)
						+ " " + resultSet.getString(4));

				System.out.println("\nUsing Absolute positive value");
				resultSet.absolute(3);
				System.out.println(resultSet.getString(1) + " " + resultSet.getString(2) + " " + resultSet.getString(3)
						+ " " + resultSet.getString(4));

				System.out.println("\nUsing Absolute negative value");
				resultSet.absolute(-3);
				System.out.println(resultSet.getString(1) + " " + resultSet.getString(2) + " " + resultSet.getString(3)
						+ " " + resultSet.getString(4));

				System.out.println("\nUsing Relative positive value");
				resultSet.relative(2);
				System.out.println(resultSet.getString(1) + " " + resultSet.getString(2) + " " + resultSet.getString(3)
						+ " " + resultSet.getString(4));

				System.out.println("\nUsing Relative negative value");
				resultSet.relative(-1);
				System.out.println(resultSet.getString(1) + " " + resultSet.getString(2) + " " + resultSet.getString(3)
						+ " " + resultSet.getString(4));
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
