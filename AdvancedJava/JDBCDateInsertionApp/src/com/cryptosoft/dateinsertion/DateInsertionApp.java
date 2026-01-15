package com.cryptosoft.dateinsertion;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Scanner;

public class DateInsertionApp {

	private static final String SQL_INSERT_QUERY = "INSERT INTO DATEINSERTION(SNAME,SADDRESS,DOB,DOM,DOJ)VALUES(?,?,?,?,?)";

	public static void main(String[] args) {
		Connection connection = null;
		Scanner s = null;
		PreparedStatement pstmt = null;
		try {
			connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/advancedjava", "root", "A@arshad123");
			if (connection != null) {
				s = new Scanner(System.in);
				pstmt = connection.prepareStatement(SQL_INSERT_QUERY);

				if (pstmt != null) {

					System.out.print("Enter the name : ");
					pstmt.setString(1, s.nextLine());

					System.out.print("Enter the address : ");
					pstmt.setString(2, s.nextLine());

					System.out.print("Enter Date of Birth as dd-MM-yyyy : ");
					Date sDob = new Date(new SimpleDateFormat("dd-MM-yyyy").parse(s.next()).getTime());
					pstmt.setDate(3, sDob);

					System.out.print("Enter Date of Marriage as MM-dd-yyyy : ");
					Date sDom = new Date(new SimpleDateFormat("MM-dd-yyyy").parse(s.next()).getTime());
					pstmt.setDate(4, sDom);

					System.out.print("Enter Date of Joining as yyyy-MM-dd : ");
					Date sDoj = Date.valueOf(s.next());
					pstmt.setDate(5, sDoj);
					System.out.println("No. of rows affected : " + pstmt.executeUpdate());
				}
			}
		} catch (SQLException se) {
			se.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (pstmt != null) {
				try {
					pstmt.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
			if (s != null) {
				s.close();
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
