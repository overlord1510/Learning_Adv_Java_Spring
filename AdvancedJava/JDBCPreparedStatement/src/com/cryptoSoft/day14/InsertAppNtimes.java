package com.cryptoSoft.day14;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

import com.cryptoSoft.factory.JdbcConnection;

public class InsertAppNtimes {

	private static final String INSERTQUERY = "INSERT INTO STUDENT(sname,sage,saddress) VALUES(?,?,?)";

	public static void main(String[] args) {
		Connection connection = null;
		PreparedStatement pstmt=null;
		ResultSet resultSet = null;
		Scanner s = null;
		try {
			connection = JdbcConnection.getConnection();
			if (connection != null) {
				pstmt = connection.prepareStatement(INSERTQUERY);
				while (true) {
					s = new Scanner(System.in);
					System.out.print("Enter the Name :: ");
					String name = s.next();
					System.out.print("Enter the Age :: ");
					int age = s.nextInt();
					System.out.print("Enter the Address :: ");
					String addrs = s.next();
					pstmt.setString(1, name);
					pstmt.setInt(2, age);
					pstmt.setString(3, addrs);
					int rowCount = pstmt.executeUpdate();
					if (rowCount != 0) {
						System.out.println("No. of Rows affected :: " + rowCount);
					} else
						System.out.println("Insert Failed");
					System.out.print("Want to insert one more record :[YES|NO] :: ");
					if (s.next().equalsIgnoreCase("no")) {
						s.nextLine();
						break;
					}
				}
			}
		} catch (ClassNotFoundException ce) {
			ce.printStackTrace();
		} catch (SQLException se) {
			se.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JdbcConnection.closeResources(connection, null, pstmt, resultSet, s);
		}
	}
}
