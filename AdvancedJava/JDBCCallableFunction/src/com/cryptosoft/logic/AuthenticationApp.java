package com.cryptosoft.logic;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Scanner;

import com.cryptosoft.factory.JDBCUtils;

public class AuthenticationApp {

	private static final String SQL_STORED_QUERY = "{CALL AUTHENTICATION(?,?,?)}";

	public static void main(String[] args) {
		Connection connection = null;
		CallableStatement callableStatement = null;

		Scanner s = null;
		try {
			connection = JDBCUtils.dbConnection("jdbc:oracle:thin:@localhost:1521:XE", "System", "A@arshad123");
			if (connection != null) {
				callableStatement = connection.prepareCall(SQL_STORED_QUERY);
				s = new Scanner(System.in);
				if (callableStatement != null && s != null) {
					System.out.print("Enter username :: ");
					callableStatement.setString(1, s.next());
					System.out.print("Enter password :: ");
					callableStatement.setString(2, s.next());
					callableStatement.registerOutParameter(3, Types.VARCHAR);
					callableStatement.execute();
					System.out.println(callableStatement.getString(3));
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			s.close();
			try {
				JDBCUtils.closeResources(connection, callableStatement, null, null);
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

}
