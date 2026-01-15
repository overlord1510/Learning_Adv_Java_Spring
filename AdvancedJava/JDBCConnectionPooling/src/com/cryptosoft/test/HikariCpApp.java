package com.cryptosoft.test;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public class HikariCpApp {

	private static final String PATH = "D:\\eclipse\\Aman Programs\\AdvancedJava\\JDBCConnectionPooling\\src\\com\\cryptosoft\\cfg\\hikariCPProps.properties";
	private static final String SQL_SELECTQUERY = "SELECT SNAME,SAGE,SADDRESS FROM advancedjava.student";

	public static void main(String[] args) {
		HikariConfig config = new HikariConfig(PATH);
		HikariDataSource dataSource = null;
		Connection connection = null;
		Statement statement = null;
		ResultSet resultSet = null;
		try {
			dataSource = new HikariDataSource(config);
			if (dataSource != null) {
				connection = dataSource.getConnection();
			}
			if (connection != null) {
				statement = connection.createStatement();
			}
			if (statement != null) {
				resultSet = statement.executeQuery(SQL_SELECTQUERY);
			}
			if (resultSet != null) {
				while (resultSet.next()) {
					System.out.println(
							resultSet.getString(1) + "\t" + resultSet.getString(2) + "\t" + resultSet.getString(3));
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (Exception e) {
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
			if (dataSource != null) {
				dataSource.close();
			}
		}

	}

}
