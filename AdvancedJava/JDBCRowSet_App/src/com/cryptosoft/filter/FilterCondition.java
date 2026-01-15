package com.cryptosoft.filter;

import java.sql.SQLException;

import javax.sql.RowSet;
import javax.sql.rowset.Predicate;

public class FilterCondition implements Predicate {

	private String prefix;

	public FilterCondition(String ch) {
		this.prefix = ch;
	}

	public boolean evaluate(RowSet rs) {
		try {
			String tmp = rs.getString("empName");
			if (tmp.startsWith(prefix)) {
				return true;
			} else
				return false;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean evaluate(Object value, int column) throws SQLException {
		return false;
	}

	public boolean evaluate(Object value, String columnName) throws SQLException {
		return false;
	}

}
