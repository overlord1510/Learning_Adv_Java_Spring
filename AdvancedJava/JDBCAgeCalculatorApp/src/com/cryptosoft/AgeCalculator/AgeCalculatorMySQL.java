package com.cryptosoft.AgeCalculator;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class AgeCalculatorMySQL {

//	private static final String SQL_SELECT_QUERY = "SELECT DATEDIFF(NOW(),DOB)/365.2 FROM DATEINSERTION WHERE SNAME=?";
	private static final String SQL_SELECT_QUERY = "SELECT FROM_DAYS(DATEDIFF(NOW(),DOB)) FROM DATEINSERTION WHERE SNAME=?";

	public static void main(String[] args) {
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		Scanner s = null;
		ResultSet resultSet = null;
		try {
			String url = "jdbc:mysql://localhost:3306/advancedjava";
			String user = "root";
			String password = "A@arshad123";
			connection = DriverManager.getConnection(url, user, password);
			s = new Scanner(System.in);
			if (connection != null) {
				preparedStatement = connection.prepareStatement(SQL_SELECT_QUERY);
			}
			if (preparedStatement != null) {
				System.out.print("Enter the name : ");
				preparedStatement.setString(1, s.nextLine());
				resultSet = preparedStatement.executeQuery();
			}
			if (resultSet != null) {
				if (resultSet.next()) {
//					System.out.println(resultSet.getInt(1));
//					System.out.println(resultSet.getFloat(1));
					System.out.println(resultSet.getString(1));					
					System.out.println(resultSet.getDate(1));					
				} else
					System.out.println("NO RECORD FOUND");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
