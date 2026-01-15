package com.cryptosoft.clobInsertion;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class InsertionInOracle {
	private static final String SQL_INSERT_QUERY = "INSERT INTO NAUKRI_PROFILE(SLNO,NAME,ADDRESS,QUALIFICATION,RESUME) VALUES(PID_SEQUENCE.NEXTVAL,?,?,?,?)";

	public static void main(String[] args) {
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		Scanner s = null;
		Reader r = null;
		try {
			connection = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE", "System", "A@arshad123");
			if (connection != null) {
				s = new Scanner(System.in);
				if (connection != null) {
					preparedStatement = connection.prepareStatement(SQL_INSERT_QUERY);
					if (preparedStatement != null) {
						System.out.print("Enter the Name : ");
						preparedStatement.setString(1, s.nextLine());
						System.out.print("Enter the Address : ");
						preparedStatement.setString(2, s.nextLine());
						System.out.print("Enter the Qualification : ");
						preparedStatement.setString(3, s.nextLine());
						
						System.out.print("Enther the path of the Resume : ");
						r= new FileReader(s.nextLine());
						preparedStatement.setCharacterStream(4, r);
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
			if (r != null) {
				try {
					r.close();
				} catch (IOException e) {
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
