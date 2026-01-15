package com.cryptosoft.logic;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

public class Batch_Processing {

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
				URL = properties.getProperty("jdbc.url");
				USER = properties.getProperty("jdbc.user");
				PASSWORD = properties.getProperty("jdbc.password");
			}
		} catch (IOException e1) {
			e1.printStackTrace();
		}
		try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD)) {
			if (connection != null) {
				try (Statement statement = connection.createStatement()) {
					statement.addBatch("insert into employee values(2,'V.V.s','All rounder',12000)");
					statement.addBatch("update employee set salary=salary+1000 where empno<=10");
					statement.addBatch("insert into employee values(20,'Naraiyan','bowler',10000)");
					statement.addBatch("delete from employee where empname='virat'");
					int[] res = statement.executeBatch();
					int total = 0;
					for (int i = 0; i < res.length; i++) {
						total = total + res[i];
						System.out.println((i + 1) + " Query of batch has affected :: " + res[i] + " records");
					}
					System.out.println("Total No of rows affected :: " + total);
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
