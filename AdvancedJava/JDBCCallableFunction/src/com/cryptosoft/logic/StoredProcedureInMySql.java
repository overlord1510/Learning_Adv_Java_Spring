package com.cryptosoft.logic;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import com.cryptosoft.factory.JDBCUtils;

public class StoredProcedureInMySql {

	private static final String SELECT_SQL_QUERY = "{CALL P_GET_PRODUCT_DETAILS(?,?)}";

	public static void main(String[] args) {
		
		boolean flag=false;
		
		Connection connection = null;
		CallableStatement callableStatement = null;
		ResultSet resultSet = null;

		Scanner s = null;
		try {
			connection = JDBCUtils.dbConnection("jdbc:mysql:///advancedjava", "root", "A@arshad123");
			callableStatement = connection.prepareCall(SELECT_SQL_QUERY);
			s = new Scanner(System.in);
			if (callableStatement != null && s != null) {
				callableStatement.setString(1, s.next());
				callableStatement.setString(2, s.next());
				s.close();
				if (callableStatement.execute()) {
					resultSet = callableStatement.getResultSet();
					if (resultSet != null) {
						while (resultSet.next()) {
							System.out.println(resultSet.getString("pname") + " " + resultSet.getInt("price") + " "
									+ resultSet.getInt("quantity"));
							flag=true;
						}
						if (flag) {
							System.out.println("RECORDS FOUND");
						}else System.out.println("NO RECORDS");
					}
				} else {
					System.out.println("DML");
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}catch (Exception e) {
			e.printStackTrace();
		}finally {
			try {
				JDBCUtils.closeResources(connection, null, callableStatement, resultSet);
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

}
