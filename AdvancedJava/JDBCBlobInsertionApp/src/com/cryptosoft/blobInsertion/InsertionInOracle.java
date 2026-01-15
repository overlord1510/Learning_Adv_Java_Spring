package com.cryptosoft.blobInsertion;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class InsertionInOracle {

	private static final String SQL_INSERT_QUERY = "INSERT INTO BIODATA(PID,PNAME,PAGE,PADDRESS,PHONE_NO,IMAGE) VALUES(PID_SEQUENCE.NEXTVAL,?,?,?,?,?)";

	public static void main(String[] args) {
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		Scanner s = null;
		FileInputStream fis = null;
		try {
			connection = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE", "System", "A@arshad123");
			if (connection != null) {
				s = new Scanner(System.in);
				if (connection != null) {
					preparedStatement = connection.prepareStatement(SQL_INSERT_QUERY);
					if (preparedStatement != null) {

						System.out.print("Enter the Name : ");
						preparedStatement.setString(1, s.nextLine());
						System.out.print("Enter the Age : ");
						preparedStatement.setInt(2, s.nextInt());
						s.nextLine();
						System.out.print("Enter the Address : ");
						preparedStatement.setString(3, s.nextLine());
						System.out.print("Enter the Phone No. : ");
						preparedStatement.setLong(4, s.nextLong());
						System.out.print("Enther the path of the image : ");
						s.nextLine();
						fis = new FileInputStream(s.nextLine());
						preparedStatement.setBinaryStream(5, fis);
						System.out.println("No. of rows affected : " + preparedStatement.executeUpdate());
					}
				}
			}
		} catch (SQLException | FileNotFoundException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			s.close();
			if (fis != null) {
				try {
					preparedStatement.close();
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
