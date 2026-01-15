package com.cryptosoft.logic;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Scanner;

import com.cryptosoft.factory.JDBCUtils;

public class SelectStudentApp {

	private static final String SQL_STORED_QUERY = "{?= call GET_STUDENT(?,?,?)}";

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
					callableStatement.setInt(2, s.nextInt());
					callableStatement.registerOutParameter(3, Types.VARCHAR);
					callableStatement.registerOutParameter(4, Types.VARCHAR);
					callableStatement.registerOutParameter(1, Types.FLOAT);
					callableStatement.execute();
					System.out.println(callableStatement.getString(3));
					System.out.println(callableStatement.getString(4));
					System.out.println(callableStatement.getFloat(1));
				}
			}
		} catch (SQLException e) {
			if (e.getErrorCode()==1403) {
				System.out.println("NO DATA FOUND");
			}else {
				e.printStackTrace();
			}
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
