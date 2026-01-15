package com.cryptosoft.test;

import java.sql.SQLException;

import com.cryptosoft.filter.FilterCondition;
import com.sun.rowset.FilteredRowSetImpl;

public class FilteredRowSetApp {

	public static void main(String[] args) {
		try (FilteredRowSetImpl filteredRowSetImpl = new FilteredRowSetImpl()) {
			filteredRowSetImpl.setUrl("jdbc:oracle:thin:@localhost:1521:XE");
			filteredRowSetImpl.setUsername("System");
			filteredRowSetImpl.setPassword("A@arshad123");
			filteredRowSetImpl.setCommand("SELECT EMPNO,EMPNAME,JOB,SALARY FROM EMPLOYEE");
			filteredRowSetImpl.setFilter( new FilterCondition("d"));
			filteredRowSetImpl.execute();
			while (filteredRowSetImpl.next()) {
				System.out.println(filteredRowSetImpl.getString(1) + "\t" + filteredRowSetImpl.getString(2) + "\t"
						+ filteredRowSetImpl.getString(3) + "\t" + filteredRowSetImpl.getString(4));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
