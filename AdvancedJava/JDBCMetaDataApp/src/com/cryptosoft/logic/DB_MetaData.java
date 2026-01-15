package com.cryptosoft.logic;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DB_MetaData {

	public static void main(String[] args) {
		try (Connection connection = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE", "System",
				"A@arshad123")) {
			DatabaseMetaData dm = null;
			if (connection != null) {
				dm = connection.getMetaData();
			}
			if (dm != null) {
				System.out.println("Implementation ClassName :: " + dm.getClass().getName());
				System.out.println("Software Name :: " + dm.getDatabaseProductName());
				System.out.println("Database Major Version :: " + dm.getDatabaseMajorVersion());
				System.out.println("Database Minor Version :: " + dm.getDatabaseMinorVersion());
				System.out.println("Database Product Version :: " + dm.getDatabaseProductVersion());
				System.out.println("Driver Major Version :: " + dm.getDriverMajorVersion());
				System.out.println("Driver Minor Version :: " + dm.getDriverMinorVersion());
				System.out.println("Max Column :: " + dm.getMaxColumnsInTable());
				System.out.println("Max Column in select :: " + dm.getMaxColumnsInSelect());
				System.out.println("Supports PL/Sql Stored Procedures :: "+dm.supportsStoredProcedures());
				System.out.println("Supports Stored Functions :: "+dm.supportsStoredFunctionsUsingCallSyntax());
				System.out.println("All Numeric function :: "+dm.getNumericFunctions());
				System.out.println("All SQL Keywords :: "+dm.getSQLKeywords());
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
