package com.cryptosoft.test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ExcelInsertApp {

	private static final String SQL_INSERT_QUERY = "insert into Student.sheet1(s_no,s_name,s_add) values (5,'J.K','KKR')";

	public static void main(String[] args) {
		try(Connection connection = DriverManager.getConnection("jdbc:Excel:///D:\\eclipse\\Aman Programs\\AdvancedJava\\JDBCExcelApp\\src")){
			try(Statement statement = connection.createStatement()){
				int rowaffected=statement.executeUpdate(SQL_INSERT_QUERY);
				if (rowaffected==0) {
					System.out.println("Insert Failed");
				}else System.out.println("Inserted");
			}
		}catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
