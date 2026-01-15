package com.cryptosoft.logic;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;

public class Result_Set_MetaData {

	private static final String SQL_SELECT_QUERY = "SELECT EMPNO,EMPNAME,JOB,SALARY FROM EMPLOYEE";

	public static void main(String[] args) {
		try (Connection connection = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE", "System",
				"A@arshad123")) {
			if (connection != null) {
				try(PreparedStatement preparedStatement =connection.prepareStatement(SQL_SELECT_QUERY)){
					if (preparedStatement != null) {
						try(ResultSet resultSet = preparedStatement.executeQuery()){
							ResultSetMetaData rsmd=null;
							if (resultSet != null) {
								rsmd=resultSet.getMetaData();
							}
							if (rsmd != null) {
								int count= rsmd.getColumnCount();
								System.out.println("No of columns :: "+count);
								for (int i = 1; i <= count; i++) {
									System.out.print(rsmd.getColumnLabel(i)+"\t");
								}
								System.out.println();
								for (int i = 1; i <= count; i++) {
									System.out.print(rsmd.getColumnTypeName(i)+" ");
								}
								System.out.println();
								while (resultSet.next()) {
									for (int i = 1; i <=count; i++) {
										System.out.print(resultSet.getString(i)+"\t");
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
