package com.cryptosoft.clobRetrieval;

import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class ClobRetrievalOracle {

	private static final String SQL_SELECT_QUERY = "SELECT SLNO,NAME,ADDRESS,QUALIFICATION,RESUME FROM NAUKRI_PROFILE WHERE NAME=?";

	public static void main(String[] args) {
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		ResultSet resultSet = null;

		Scanner s = null;
		Writer writer = null;
		Reader reader = null;
		try {
			connection = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE", "System", "A@arshad123");
			if (connection != null) {
				preparedStatement = connection.prepareStatement(SQL_SELECT_QUERY);
				if (preparedStatement != null) {
					s = new Scanner(System.in);
					System.out.print("Enter the name : ");
					preparedStatement.setString(1, s.nextLine());
					resultSet = preparedStatement.executeQuery();
					if (resultSet != null) {
						if (resultSet.next()) {
							System.out.println("Id\t\t:" + resultSet.getInt("slno"));
							System.out.println("Name\t\t:" + resultSet.getString("name"));
							System.out.println("Address\t\t:" + resultSet.getString("address"));
							System.out.println("Qualification\t\t:" + resultSet.getString("qualification"));
							reader = resultSet.getCharacterStream("resume");
							if (reader != null) {
								String path = "D:\\eclipse\\Aman Programs\\AdvancedJava\\CLOBRetrievedFolder\\resumeOracle.txt";
								writer = new FileWriter(path);
								if (writer != null) {
									int data = -1;
									while ((data = reader.read()) != -1) {
										writer.write(data);
									}
									System.out.println("Data Copied to : " + path);
								}
							}
						} else {
							System.out.println("NO RECORD FOUND");
						}
					}
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (writer != null) {
				try {
					writer.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			if (reader != null) {
				try {
					reader.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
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
