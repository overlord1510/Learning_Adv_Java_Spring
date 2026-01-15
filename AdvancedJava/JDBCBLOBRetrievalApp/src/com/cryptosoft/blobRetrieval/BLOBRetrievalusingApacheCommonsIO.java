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

import org.apache.commons.io.IOUtils;

public class BLOBRetrievalusingApacheCommonsIO {

	private static final String SELECT_QUERY = "SELECT PID,PNAME,PAGE,PADDRESS,PHONE_NO,IMAGE FROM BIODATA WHERE PID=?";

	public static void main(String[] args) {
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		ResultSet resultSet = null;

		Scanner s = null;
		InputStream inputStream = null;
		OutputStream outputStream = null;
		try {
			connection = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE", "System", "A@arshad123");
			if (connection != null) {
				preparedStatement = connection.prepareStatement(SELECT_QUERY);
				if (preparedStatement != null) {
					s = new Scanner(System.in);
					preparedStatement.setInt(1, s.nextInt());
					resultSet = preparedStatement.executeQuery();
					if (resultSet != null) {
						if (resultSet.next()) {
							System.out.println("ID\t\t : " + resultSet.getInt("pid"));
							System.out.println("Name\t\t : " + resultSet.getString("pname"));
							System.out.println("Age\t\t : " + resultSet.getInt("page"));
							System.out.println("Address\t\t : " + resultSet.getString("paddress"));
							System.out.println("Phone No.\t : " + resultSet.getLong("phone_no"));
							inputStream = resultSet.getBinaryStream("image");
							if (inputStream != null) {
								String path = "D:\\eclipse\\Aman Programs\\AdvancedJava\\BLOBRetrievedFolder\\copiedOracleApacheIO.jpg";
								outputStream = new FileOutputStream(path);
								if (outputStream != null) {
									int size = IOUtils.copy(inputStream, outputStream);
									System.out.println("Bytes Copied : " + size);
									System.out.println("Data Copied to path : " + path);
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
			if (outputStream != null) {
				try {
					s.close();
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
