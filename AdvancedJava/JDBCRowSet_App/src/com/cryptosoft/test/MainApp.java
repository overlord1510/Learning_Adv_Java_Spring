package com.cryptosoft.test;

import java.sql.SQLException;

import javax.sql.RowSet;
import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.FilteredRowSet;
import javax.sql.rowset.JoinRowSet;
import javax.sql.rowset.RowSetFactory;
import javax.sql.rowset.RowSetProvider;
import javax.sql.rowset.WebRowSet;

public class MainApp {
	public static void main(String[] args) {
		try {
			RowSetFactory factory = RowSetProvider.newFactory();
			RowSet rowSet = factory.createJdbcRowSet();
			CachedRowSet cachedRowSet = factory.createCachedRowSet();
			WebRowSet webRowSet = factory.createWebRowSet();
			FilteredRowSet filteredRowSet = factory.createFilteredRowSet();
			JoinRowSet joinRowSet = factory.createJoinRowSet();
			System.out.println("Implementation Class Name of RowSet \t\t:: " + rowSet.getClass().getName());
			System.out.println("Implementation Class Name of CachedRowSet \t:: " + cachedRowSet.getClass().getName());
			System.out.println("Implementation Class Name of WebRowSet \t\t:: " + webRowSet.getClass().getName());
			System.out.println("Implementation Class Name of FilteredRowSet \t:: " + filteredRowSet.getClass().getName());
			System.out.println("Implementation Class Name of JoinRowSet \t:: " + joinRowSet.getClass().getName());
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
