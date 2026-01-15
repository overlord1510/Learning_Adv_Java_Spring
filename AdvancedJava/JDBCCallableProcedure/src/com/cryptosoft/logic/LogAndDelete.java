package com.cryptosoft.logic;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Scanner;

import com.cryptosoft.factory.JDBCUtils;

import oracle.jdbc.internal.OracleTypes;

public class LogAndDelete {

	private static final String SQL_STORED_QUERY = "{?= call FX_VIEW_DELETE_STUDENT(?,?)}";

	public static void main(String[] args) {
		Connection connection = null;
		CallableStatement callableStatement = null;
		ResultSet resultSet = null;

		Scanner s = null;
		try {
			connection = JDBCUtils.dbConnection("jdbc:oracle:thin:@localhost:1521:XE", "System", "A@arshad123");
			if (connection != null) {
				callableStatement = connection.prepareCall(SQL_STORED_QUERY);
				s = new Scanner(System.in);
				if (callableStatement != null && s != null) {
					System.out.print("Enter the Id to be searched :: ");
					callableStatement.setInt(2, s.nextInt());
					callableStatement.registerOutParameter(1, Types.VARCHAR);
					callableStatement.registerOutParameter(3, OracleTypes.CURSOR);
					callableStatement.execute();
					resultSet = (ResultSet)callableStatement.getObject(3);
					if (resultSet != null) {
						if (resultSet.next()) {
							System.out.println(resultSet.getInt(1) + " " + resultSet.getString(2) + " "
									+ resultSet.getString(3) + " " + resultSet.getFloat(4));
						} else {
							System.out.println("NO RECORD FOUND ");
						}
					}
					System.out.println("Result is :: " + callableStatement.getString(1));
				}
			}
		} catch (SQLException e) {
			if (e.getErrorCode() == 1403) {
				System.out.println("NO DATA FOUND");
			} else {
				e.printStackTrace();
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			s.close();
			try {
				JDBCUtils.closeResources(connection, callableStatement, null, resultSet);
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

}
