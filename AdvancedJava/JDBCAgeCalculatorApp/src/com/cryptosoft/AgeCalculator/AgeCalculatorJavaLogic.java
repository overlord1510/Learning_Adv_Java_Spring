package com.cryptosoft.AgeCalculator;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class AgeCalculatorJavaLogic {

	private static final String SQL_SELECT_QUERY = "SELECT DOB FROM DATEINSERTION WHERE SNAME=?";

	public static void main(String[] args) {
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		Scanner s = null;
		ResultSet resultSet = null;
		try {			
			connection = extracted();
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
					System.out.println((new Date().getTime()- resultSet.getDate(1).getTime())/(365.2f*24*60*60*1000));
					
				} else
					System.out.println("NO RECORD FOUND");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static Connection extracted() throws SQLException {
		Connection connection;
		String sqlUrl = "jdbc:mysql:///advancedjava";
		String oracleUrl = "jdbc:oracle:thin:@localhost:1521:XE";
		String sqlUser = "root";
		String oracleUser = "System";
		String password = "A@arshad123";
		connection = DriverManager.getConnection(oracleUrl, oracleUser, password);
		return connection;
	}

}
