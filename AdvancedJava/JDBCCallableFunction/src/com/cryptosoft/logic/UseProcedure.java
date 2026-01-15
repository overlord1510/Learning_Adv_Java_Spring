package com.cryptosoft.logic;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;

import com.cryptosoft.factory.JDBCUtils;

public class UseProcedure {

	private static final String CALLABLE_SQL_QUERY = "{CALL FIRST_PROCEDURE(?,?,?)} ";

	public static void main(String[] args) {
		Connection connection = null;
		CallableStatement callableStatement = null;
		try {
			connection = JDBCUtils.dbConnection("jdbc:oracle:thin:@localhost:1521:XE", "System", "A@arshad123");
			callableStatement = connection.prepareCall(CALLABLE_SQL_QUERY);
			if (callableStatement != null) {
				callableStatement.setInt(1, 10);
				callableStatement.setInt(2, 20);
				callableStatement.registerOutParameter(3, Types.INTEGER);
				callableStatement.execute();
				System.out.println(callableStatement.getInt(3));
			}
		} catch (SQLException e) {
			if (e.getErrorCode()==1017) {
				System.out.println("invalid username/password\nlogin denied");
			} else {
				e.printStackTrace();
			}
		}
	}

}
