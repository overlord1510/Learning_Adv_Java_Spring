package com.cryptosoft.logic;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Properties;
import java.util.Scanner;

public class TransactionApp {
	private static final String SQL_AUTH_QUERY = "SELECT count(*) FROM CUST_AUTH WHERE USERNAME=? AND PASS=?";
	private static final String SOURCE_QUERY = "UPDATE CUST_DETAILS SET BALANCE = BALANCE-? where account_no=?";
	private static final String RECEIVER_QUERY = "UPDATE CUST_DETAILS SET BALANCE = BALANCE+? where account_no=?";
	private static String PATH = "D:\\eclipse\\Aman Programs\\AdvancedJava\\JDBCTransactionApp\\src\\com\\cryptosoft\\cfg\\jdbc.properties";
	private static String URL, USER, PASSWORD;

	public static void main(String[] args) {
		FileInputStream fileInputStream = usingProperties();
		Connection connection = null;
		PreparedStatement preparedStatementAuth = null, statementSource = null, statementReciever = null;
		ResultSet resultSet = null;

		Scanner s = null;
		boolean flagCredentials = false, check = true;
		try {
			connection = dbConnection();
			if (connection != null) {
				connection.setAutoCommit(false);
				preparedStatementAuth = connection.prepareStatement(SQL_AUTH_QUERY);
				s = new Scanner(System.in);
				if (preparedStatementAuth != null && s != null) {
					System.out.print("Enter the username :: ");
					preparedStatementAuth.setString(1, s.next());
					System.out.print("Enter the password :: ");
					preparedStatementAuth.setString(2, s.next());
					resultSet = preparedStatementAuth.executeQuery();
					if (resultSet != null) {
						if (resultSet.next()) {
							if (resultSet.getString(1).equals("1")) {
								flagCredentials = true;
							} else
								System.out.println("INVALID CREDENTIALS");
						}
					}
				}
				if (flagCredentials) {
					statementSource = connection.prepareStatement(SOURCE_QUERY);
					statementReciever = connection.prepareStatement(RECEIVER_QUERY);
					System.out.print("ENTER YOUR ACCOUNT NUMBER :: ");
					statementSource.setLong(2, s.nextLong());
					System.out.print("ENTER RECEIVER'S ACCOUNT NUMBER :: ");
					statementReciever.setLong(2, s.nextLong());
					System.out.print("ENTER THE AMOUNT TO BE TRANSFERED :: ");
					double val = s.nextDouble();
					statementSource.setDouble(1, val);
					statementReciever.setDouble(1, val);
					int val1 = statementSource.executeUpdate();
					int val2 = statementReciever.executeUpdate();
					if (val1 == 1 && val2 == 1) {
						check = false;
					}
				}

			}
		} catch (SQLException e) {
			check = true;
			e.printStackTrace();
		} finally {
			if (check) {
				try {
					connection.rollback();
					System.out.println("Rolled back");
				} catch (SQLException e) {
					e.printStackTrace();
				}
			} else {
				try {
					connection.commit();
					System.out.println("Commited");
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
			if (statementReciever != null) {
				try {
					statementReciever.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
			if (statementSource != null) {
				try {
					statementSource.close();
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
			if (fileInputStream != null) {
				try {
					fileInputStream.close();
					System.out.println("executed");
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
