package com.cryptosoft.test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ExcelSelectApp {
	private static final String SQL_SELECT_QUERY = "select s_no,s_name,s_add from student.sheet1";

	public static void main(String[] args) {
		Connection connection = null;
		Statement statement = null;
		ResultSet resultSet = null;
		try {
			connection = DriverManager
					.getConnection("jdbc:Excel:///D:\\eclipse\\Aman Programs\\AdvancedJava\\JDBCExcelApp\\src");
			if (connection != null) {
				statement = connection.createStatement();
			}
			if (statement != null) {
				resultSet = statement.executeQuery(SQL_SELECT_QUERY);
			}
			if (resultSet != null) {
				while (resultSet.next())
					System.out.println(resultSet.getString("s_no") + "\t" + resultSet.getString("s_name") + "\t"
							+ resultSet.getString("s_add"));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (resultSet != null) {
				try {
					resultSet.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
			if (statement != null) {
				try {
					statement.close();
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
