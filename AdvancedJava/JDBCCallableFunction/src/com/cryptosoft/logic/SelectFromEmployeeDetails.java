package com.cryptosoft.logic;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Scanner;

import com.cryptosoft.factory.JDBCUtils;

public class SelectFromEmployeeDetails {

	private static final String SELECT_QUERY = "{CALL P_GET_EMPLOYEE_DETAILS(?,?,?,?)}";

	public static void main(String[] args) {
		Connection connection = null;
		CallableStatement callableStatement = null;

		Scanner s = null;
		try {
			connection = JDBCUtils.dbConnection("jdbc:oracle:thin:@localhost:1521:XE", "System", "A@arshad123");
			if (connection != null) {
				callableStatement = connection.prepareCall(SELECT_QUERY);
				s = new Scanner(System.in);
				if (callableStatement != null && s != null) {
					System.out.print("Enter Id to be Searcherd for :: ");
					callableStatement.setInt(1, s.nextInt());
					callableStatement.registerOutParameter(2, Types.VARCHAR);
					callableStatement.registerOutParameter(3, Types.VARCHAR);
					callableStatement.registerOutParameter(4, Types.INTEGER);
					callableStatement.execute();
					System.out.println("Name\t\t:: " + callableStatement.getString(2));
					System.out.println("Designation\t:: " + callableStatement.getString(3));
					System.out.println("Salary\t\t:: " + callableStatement.getString(4));
				}
			} else
				System.out.println("CONNECTION COULD NOT BE ESTABLISHED");
		} catch (SQLException e) {
			if (e.getErrorCode() == 1403) {
				System.out.println("NO RECORDS FOUND");
			} else if (e.getErrorCode() == 1017) {
				System.out.println("INVALID USERNAME/PASSWORD\nLOGIN DENIED");
			} else {
				e.printStackTrace();
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				JDBCUtils.closeResources(connection, callableStatement, null, null);
			} catch (SQLException e) {
				e.printStackTrace();
			}
			if (s != null) {
				s.close();
			}
		}
	}

}
