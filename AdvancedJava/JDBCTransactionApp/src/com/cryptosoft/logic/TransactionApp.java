package com.cryptosoft.logic;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class TransactionApp {
	private static String PATH = "D:\\eclipse\\Aman Programs\\AdvancedJava\\JDBCIsolationApp\\src\\com\\cryptosoft\\cfg\\jdbc.properties";
	private static String URL, USER, PASSWORD;

	public static void main(String[] args) {
		FileInputStream fileInputStream = usingProperties();
		Connection connection = null;
		try {
			connection = dbConnection();
			if (connection != null) {
				System.out.println(connection.getTransactionIsolation());
				connection.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
				System.out.println(connection.getTransactionIsolation());
				
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (connection != null) {
				try {
					connection.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
			if (fileInputStream != null) {
				try {
					fileInputStream.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}
	}

	public static Connection dbConnection() throws SQLException {
		Connection connection;
		connection = DriverManager.getConnection(URL, USER, PASSWORD);
		return connection;
	}

	public static FileInputStream usingProperties() {
		FileInputStream fileInputStream = null;
		Properties properties = null;
		try {
			fileInputStream = new FileInputStream(PATH);
			if (fileInputStream != null) {
				properties = new Properties();
				if (properties != null) {
					properties.load(fileInputStream);
					URL = properties.getProperty("jdbc.url");
					USER = properties.getProperty("jdbc.user");
					PASSWORD = properties.getProperty("jdbc.password");
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		return fileInputStream;
	}
}
