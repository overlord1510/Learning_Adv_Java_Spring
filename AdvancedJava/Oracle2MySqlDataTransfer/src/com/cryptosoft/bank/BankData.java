package com.cryptosoft.bank;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.cryptosoft.factory.ConnectAndClear;

public class BankData {

	private static final String SQLSELECTQUERY = "SELECT ACCNO,HOLDERNAME,BALANCE FROM SYNDICATE" ;
	private static final String SQLINSERTQUERY = "insert into canara(accno,holdername,balance)values(?,?,?)";

	public static void main(String[] args) {
		
		Connection oracleCon=null;
		Statement statement=null;
		ResultSet resultSet= null;
		
		Connection mySqlCon=null;
		PreparedStatement preparedStatement=null;
		try {
			mySqlCon = ConnectAndClear.jdbcConnection("jdbc:mysql://localhost:3306/advancedjava","root","A@arshad123");
			oracleCon = ConnectAndClear.jdbcConnection("jdbc:oracle:thin:@localhost:1521:XE","System","A@arshad123");
			if (oracleCon != null) {
				statement=oracleCon.createStatement();
				if (statement != null) {
					resultSet = statement.executeQuery(SQLSELECTQUERY);
				}
			}
			if (mySqlCon != null) {
				preparedStatement =mySqlCon.prepareStatement(SQLINSERTQUERY);
				if (preparedStatement != null) {
					int count=0;
					while (resultSet.next()) {
						preparedStatement.setInt(1, resultSet.getInt("ACCNO"));
						preparedStatement.setString(2, resultSet.getString("HOLDERNAME"));
						preparedStatement.setDouble(3, resultSet.getFloat("BALANCE"));
						preparedStatement.executeUpdate();
						count++;
					}
					System.out.println("Number of rows inserted :: "+count);
				}
			}
		} catch (SQLException se) {
			se.printStackTrace();
		}catch (Exception e) {
			e.printStackTrace();
		}finally {
			ConnectAndClear.closeresources(mySqlCon, preparedStatement, null);
			ConnectAndClear.closeresources(oracleCon, statement, resultSet);
		}
	}



}
