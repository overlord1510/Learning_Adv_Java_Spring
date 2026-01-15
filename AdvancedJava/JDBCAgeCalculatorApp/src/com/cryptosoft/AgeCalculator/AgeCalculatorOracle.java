package com.cryptosoft.AgeCalculator;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class AgeCalculatorOracle {

	private static final String SQL_SELECT_QUERY = "SELECT (SYSDATE - DOB)/365.2 AS SDOB FROM DATEINSERTION WHERE SNAME=?";

	public static void main(String[] args) {
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		Scanner s = null;
		ResultSet resultSet = null;
		try {
			String url = "jdbc:oracle:thin:@localhost:1521:XE";
			String user = "System";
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
					System.out.println(resultSet.getInt(1));
					System.out.println(resultSet.getFloat(1));
					System.out.println(resultSet.getString(1));
					//resultSet.getDate("sdob");
				} else
					System.out.println("NO RECORD FOUND");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
