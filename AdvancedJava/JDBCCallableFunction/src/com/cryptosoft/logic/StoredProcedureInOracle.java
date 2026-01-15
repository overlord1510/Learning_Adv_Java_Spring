package com.cryptosoft.logic;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import com.cryptosoft.factory.JDBCUtils;

import oracle.jdbc.internal.OracleTypes;;

public class StoredProcedureInOracle {

	private static final String SQL_SELECT_QUERY = "{call P_GET_EMPDETAILS_USING_DESIG (?,?,?)}";

	public static void main(String[] args) {
		Connection connection = null;
		CallableStatement callableStatement = null;
		ResultSet resultSet = null;

		Scanner s = null;
		try {
			connection = JDBCUtils.dbConnection("jdbc:oracle:thin:@localhost:1521:XE", "System", "A@arshad123");
			if (connection != null) {
				callableStatement = connection.prepareCall(SQL_SELECT_QUERY);
				s = new Scanner(System.in);
				if (callableStatement != null && s != null) {
					callableStatement.setString(1, s.next());
					callableStatement.setString(2, s.next());
					s.close();
					callableStatement.registerOutParameter(3, OracleTypes.CURSOR);
					callableStatement.execute();
					resultSet = (ResultSet) callableStatement.getObject(3);
					if (resultSet != null) {
						while (resultSet.next())
							System.out.println(resultSet.getString("empname") + " " + resultSet.getString("job") + " "
									+ resultSet.getString("salary"));
					}
				}
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			try {
				JDBCUtils.closeResources(connection, callableStatement, null, resultSet);
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}
}
