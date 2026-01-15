package com.cryptosoft.blobRetrieval;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class BlobRetrievalMySQL {

	private static final String SQL_SELECT_QUERY = "SELECT PID,PNAME,PAGE,PADDRESS,PHONE_NO,IMAGE FROM BIODATA WHERE PID=?";

	public static void main(String[] args) {
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		ResultSet resultSet = null;

		Scanner s = null;
		InputStream inputStream = null;
		OutputStream outputStream = null;
		try {
			connection = DriverManager.getConnection("jdbc:mysql:///advancedjava", "root", "A@arshad123");
			if (connection != null) {
				preparedStatement = connection.prepareStatement(SQL_SELECT_QUERY);
				if (preparedStatement != null) {
					s = new Scanner(System.in);
					preparedStatement.setInt(1, s.nextInt());
					resultSet = preparedStatement.executeQuery();
					if (resultSet != null) {
						if (resultSet.next()) {
							System.out.println("Id\t:" + resultSet.getInt("pid"));
							System.out.println("Name\t:" + resultSet.getString("pname"));
							System.out.println("Age\t:" + resultSet.getInt("page"));
							System.out.println("Address\t:" + resultSet.getString("paddress"));
							System.out.println("Phone no.\t:" + resultSet.getLong("phone_no"));
							String path = "D:\\eclipse\\Aman Programs\\AdvancedJava\\BLOBRetrievedFolder\\CopiedMySql.jpg";
							inputStream = resultSet.getBinaryStream("image");
							if (inputStream != null) {
								outputStream = new FileOutputStream(path);
								int data = -1;
								while ((data = inputStream.read()) != -1) {
									outputStream.write(data);
								}
								System.out.println("Data Copied to path : " + path);
							}
						} else {
							System.out.println("RECORD NOT FOUND");
						}
						
					}
				}
			}
		} catch (SQLException | IOException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			s.close();
			if (outputStream != null) {
				try {
					outputStream.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			if (inputStream != null) {
				try {
					inputStream.close();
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
