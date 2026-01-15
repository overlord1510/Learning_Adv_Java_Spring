package com.cryptosoft.logic;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Savepoint;
import java.sql.Statement;
import java.util.Properties;

public class SavePointExample {

	private static final String PATH = "D:\\eclipse\\Aman Programs\\AdvancedJava\\JDBCTransactionApp\\src\\com\\cryptosoft\\cfg\\jdbc.properties";
	private static String PASSWORD;
	private static String USER;
	private static String URL;

	public static void main(String[] args) {
		try (FileInputStream fileInputStream = new FileInputStream(PATH)) {
			Properties properties = null;
			if (fileInputStream != null) {
				properties = new Properties();
			}
			if (properties != null) {
				properties.load(fileInputStream);
				URL = properties.getProperty("jdbc.url");
				USER = properties.getProperty("jdbc.user");
				PASSWORD = properties.getProperty("jdbc.password");
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		Connection connection = null;
		Statement statement = null;
		try {
			connection = DriverManager.getConnection(URL, USER, PASSWORD);
			if (connection != null) {
				connection.setAutoCommit(false);
				statement = connection.createStatement();
			}
			if (statement != null) {
				statement.executeQuery("UPDATE CUST_DETAILS SET BALANCE = 154999 WHERE ACCOUNT_NO=124421");
				Savepoint sp = connection.setSavepoint();
				statement.executeQuery("UPDATE CUST_DETAILS SET BALANCE = 15000 WHERE account_no=1234567");
				System.out.println("SOMETHING WENT WRONG");
				connection.rollback(sp);
				System.out.println("ROLLING BACK TO SAVEPOINT");
				connection.commit();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			if (statement != null) {
				try {
					statement.close();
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
