package com.cryptosoft.logic;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ParameterMetaData;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;

public class Parameter_MetaData {

	private static final String SQL_INSERT_QUERY = "insert into EMPLOYEE(EMPNO,EMPNAME,JOB,SALARY)values(?,?,?,?)";

	public static void main(String[] args) {
		try (Connection connection = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE", "System",
				"A@arshad123")) {
			if (connection != null) {
				try (PreparedStatement preparedStatement = connection.prepareStatement(SQL_INSERT_QUERY)) {
					ParameterMetaData data = null;
					if (preparedStatement != null) {
						data = preparedStatement.getParameterMetaData();
					}
					if (data != null) {
						int count = data.getParameterCount();
						System.out.println("Parameter count :: " + count);
						for (int i = 1; i <= count; i++) {
							System.out.println("Parameter " + i + " type :: " + data.getParameterTypeName(i)+" Mode :: "+data.getParameterMode(i));
						}
					}
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
