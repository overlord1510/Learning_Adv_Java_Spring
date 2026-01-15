package com.cryptosoft.dateinsertion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Scanner;

public class DateInsertionApp {

	private static final String SQL_SELECT_QUERY = "SELECT SNAME,SADDRESS,DOB,DOM,DOJ FROM DATEINSERTION WHERE SNAME=?";

	public static void main(String[] args) {
		Connection connection = null;
		Scanner s = null;
		PreparedStatement pstmt = null;
		ResultSet resultSet = null;
		SimpleDateFormat simpleDateFormat=null;
		String name=null,address=null,dob = null, dom = null, doj = null;
		try {
			connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/advancedjava", "root", "A@arshad123");
			if (connection != null) {
				s = new Scanner(System.in);
				pstmt = connection.prepareStatement(SQL_SELECT_QUERY);

				if (pstmt != null) {
					System.out.print("Enter the name :: ");
					pstmt.setString(1, s.nextLine());
					resultSet = pstmt.executeQuery();
				}
				if (resultSet != null) {
					if (resultSet.next()) {
						name = resultSet.getString("sname");
						address = resultSet.getString("saddress");
						simpleDateFormat = new SimpleDateFormat("MMM-dd-yyyy");
						dob = simpleDateFormat.format(resultSet.getDate("dob"));
						dom = simpleDateFormat.format(resultSet.getDate("dom"));
						doj = simpleDateFormat.format(resultSet.getDate("doj"));
						System.out.println("Name\t: "+name);
						System.out.println("Address\t: "+address);
						System.out.println("DOB\t: "+dob);
						System.out.println("DOM\t: "+dom);
						System.out.println("DOJ\t: "+doj);
					} else
						System.out.println("No record found");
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
