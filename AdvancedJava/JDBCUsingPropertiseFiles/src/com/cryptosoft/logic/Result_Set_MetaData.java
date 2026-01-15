package com.cryptosoft.logic;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.Properties;

public class Result_Set_MetaData {

	private static final String SQL_SELECT_QUERY = "SELECT EMPNO,EMPNAME,JOB,SALARY FROM EMPLOYEE";
	private static String URL, USER, PASSWORD;
	private static String PATH = "D:\\eclipse\\Aman Programs\\AdvancedJava\\JDBCUsingPropertiseFiles\\src\\com\\cryptosoft\\cfg\\jdbc.properties";

	public static void main(String[] args) {
		Properties properties = null;
		try (FileInputStream fileInputStream = new FileInputStream(PATH)) {
			if (fileInputStream != null) {
				properties = new Properties();
			}
			if (properties != null) {
				properties.load(fileInputStream);
				URL=properties.getProperty("jdbc.url");
				USER=properties.getProperty("jdbc.user");
				PASSWORD=properties.getProperty("jdbc.password");
			}
		} catch (IOException e1) {
			e1.printStackTrace();
		}
		try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD)) {
			if (connection != null) {
				try (PreparedStatement preparedStatement = connection.prepareStatement(SQL_SELECT_QUERY)) {
					if (preparedStatement != null) {
						try (ResultSet resultSet = preparedStatement.executeQuery()) {
							ResultSetMetaData rsmd = null;
							if (resultSet != null) {
								rsmd = resultSet.getMetaData();
							}
							if (rsmd != null) {
								int count = rsmd.getColumnCount();
								System.out.println("No of columns :: " + count);
								for (int i = 1; i <= count; i++) {
									System.out.print(rsmd.getColumnLabel(i) + "\t");
								}
								System.out.println();
								for (int i = 1; i <= count; i++) {
									System.out.print(rsmd.getColumnTypeName(i) + " ");
								}
								System.out.println();
								while (resultSet.next()) {
									for (int i = 1; i <= count; i++) {
										System.out.print(resultSet.getString(i) + "\t");
									}
									System.out.println();
								}
							}
						}
					}
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
