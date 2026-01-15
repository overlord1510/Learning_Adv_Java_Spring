package com.cryptosoft.logic;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

import com.cryptosoft.factory.JDBCUtils;

public class JDBCInsertAppPostgesSql {

	private static final String SQL_SELELCT_QUERY = "INSERT INTO PRODUCT(PID,PNAME,PRICE,QUANTITY) VALUES(nextval('pid_sequence'),?,?,?)";

	public static void main(String[] args) {

		Connection connection = null;
		PreparedStatement preparedStatement = null;

		Scanner s = null;

		try {
			connection = JDBCUtils.dbConnection("jdbc:postgresql:advancedjavaPg", "postgres", "asad1510");
			if (connection != null) {
				preparedStatement = connection.prepareStatement(SQL_SELELCT_QUERY);
				s = new Scanner(System.in);
				if (preparedStatement != null && s != null) {
					System.out.print("Product Name : ");
					preparedStatement.setString(1,s.next());
					System.out.print("Product Price : ");
					preparedStatement.setInt(2,s.nextInt());
					System.out.print("Product Quantity : ");
					preparedStatement.setInt(3,s.nextInt());
					int rowAffected = preparedStatement.executeUpdate();
					if (rowAffected!=0) {
						System.out.println("No of row affected : " + rowAffected);
					} else {
						System.out.println("Insertion Failed");
					}
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				JDBCUtils.closeResources(connection, null, preparedStatement, null);
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}
}
