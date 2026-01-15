package com.cryptosoft.assignmentDay17;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import com.cryptosoft.factory.ConnectAndClear;

public class SelectLogic {

	private static final String SQLINSERTQUERY = "SELECT * FROM STUDENT WHERE SID=?";

	public static void main(String[] args) {
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		ResultSet resultSet = null;
		Scanner s = null;
		try {
			connection = ConnectAndClear.jdbcConnection();
			if (connection != null) {
				preparedStatement = connection.prepareStatement(SQLINSERTQUERY);
				if (preparedStatement != null) {
					s = new Scanner(System.in);
					if (s != null) {
						System.out.print("Enter the user id :: ");
						preparedStatement.setInt(1, s.nextInt());
					}
					resultSet = preparedStatement.executeQuery();
					if (resultSet != null) {
						if (resultSet.isBeforeFirst()) {
							System.out.println("ID\tNAME\tAGE\tADDRESS");
							while (resultSet.next()) {
								System.out.println(resultSet.getInt("sid") + "\t" + resultSet.getString("sname") + "\t"
										+ resultSet.getInt("sage") + "\t" + resultSet.getString("saddress"));
							}
						} else
							System.out.println("NO RECORD FOUND");
					}
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			ConnectAndClear.closeResources(connection, preparedStatement, resultSet, s);
		}
	}
}