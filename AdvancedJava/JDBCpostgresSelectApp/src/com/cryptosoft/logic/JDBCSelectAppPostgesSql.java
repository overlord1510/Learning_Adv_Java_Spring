package com.cryptosoft.logic;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.cryptosoft.factory.JDBCUtils;

public class JDBCSelectAppPostgesSql {

	private static final String SQL_SELELCT_QUERY = "SELECT PID, PNAME,PRICE,QUANTITY FROM PRODUCT";

	public static void main(String[] args) {

		Connection connection = null;
		PreparedStatement preparedStatement = null;
		ResultSet resultSet = null;

		try {
			connection = JDBCUtils.dbConnection("jdbc:postgresql:advancedjavaPg", "postgres", "asad1510");
			if (connection != null) {
				preparedStatement = connection.prepareStatement(SQL_SELELCT_QUERY);
				if (preparedStatement != null) {
					resultSet = preparedStatement.executeQuery();
					if (resultSet != null) {
						System.out.println("PID\t|\tPNAME\t|\tPRICE\t|\tQUANTITY");
						System.out.println("---------------------------------------------------------");
						while (resultSet.next()) {
							System.out.printf("%d\t|\t%s\t|\t%d\t|\t  x%d\n", resultSet.getInt("pid"),
									resultSet.getString("pname").toUpperCase(), resultSet.getInt("price"),
									resultSet.getInt("quantity"));
						}
					}
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				JDBCUtils.closeResources(connection, null, preparedStatement, resultSet);
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}
}
