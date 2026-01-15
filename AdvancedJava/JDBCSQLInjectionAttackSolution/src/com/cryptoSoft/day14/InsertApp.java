package com.cryptoSoft.day14;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import com.cryptoSoft.factory.JdbcConnection;

public class InsertApp {
	private static final String SQLSELECTQUERY="SELECT COUNT(*) FROM USERS WHERE NAME=? AND PASSWORD=?";
	public static void main(String[] args) {
		Connection connection = null;
		PreparedStatement pstmt = null;
		ResultSet resultSet = null;
		Scanner s = null;
		try {
			connection = JdbcConnection.getConnection();
			if (connection != null) {
				pstmt=connection.prepareStatement(SQLSELECTQUERY);
				if (pstmt != null) {
					s = new Scanner(System.in);
					System.out.print("Enter the username : ");
					String name = s.next();
					System.out.print("Enter the password : ");
					String password = s.next();
					pstmt.setString(1, name);
					pstmt.setString(2, password);
					resultSet = pstmt.executeQuery();
					if (resultSet != null) {
						if (resultSet.next()) {
							int rowCount = resultSet.getInt(1);
							if (rowCount == 1)
								System.out.println("VALID USER");
							else
								System.out.println("INVALID USER");
						}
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
			JdbcConnection.closeResources(connection, pstmt, resultSet, s);
		}
	}
}
