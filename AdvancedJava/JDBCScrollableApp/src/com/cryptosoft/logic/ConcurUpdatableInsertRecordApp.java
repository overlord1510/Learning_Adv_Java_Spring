package com.cryptosoft.logic;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Properties;

public class ConcurUpdatableInsertRecordApp {

	private static final String SQL_SELECT_QUERY = "SELECT SID,SNAME,SAGE,SADDRESS FROM STUDENT";
	private static String URL, USER, PASSWORD;
	private static String PATH = "D:\\eclipse\\Aman Programs\\AdvancedJava\\JDBCScrollableApp\\src\\com\\cryptosoft\\cfg\\jdbc.properties";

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
			if (resultSet != null) {
				System.out.println("Before Modifying ");
				System.out.println("SID\tSNAME\tSAGE\tSADDRESS");
				while (resultSet.next()) {
					System.out.println(resultSet.getString(1) + "\t" + resultSet.getString(2) + "\t"
							+ resultSet.getString(3) + "\t" + resultSet.getString(4));
				}
				
				resultSet.moveToInsertRow();
				resultSet.updateInt(1, 7);
				resultSet.updateString(2, "Manoj");
				resultSet.updateInt(3, 25);
				resultSet.updateString(4, "Bebgluru");
				resultSet.insertRow();
				resultSet.beforeFirst();
				System.out.println("After Modifying ");
				System.out.println("SID\tSNAME\tSAGE\tSADDRESS");
				while (resultSet.next()) {
					resultSet.refreshRow();
					System.out.println(resultSet.getString(1) + "\t" + resultSet.getString(2) + "\t"
							+ resultSet.getString(3) + "\t" + resultSet.getString(4));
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
