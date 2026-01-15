package com.cryptosoft.test;

import java.sql.SQLException;

import com.sun.rowset.CachedRowSetImpl;
import com.sun.rowset.JoinRowSetImpl;

public class JoinRowSetApp {

	public static void main(String[] args) {
		try (CachedRowSetImpl impl1 = new CachedRowSetImpl();
				CachedRowSetImpl impl2 = new CachedRowSetImpl();
				JoinRowSetImpl impl = new JoinRowSetImpl()) {
			impl1.setUrl("jdbc:oracle:thin:@localhost:1521:XE");
			impl1.setUsername("System");
			impl1.setPassword("A@arshad123");
			
			impl2.setUrl("jdbc:oracle:thin:@localhost:1521:XE");
			impl2.setUsername("System");
			impl2.setPassword("A@arshad123");

			impl1.setCommand("select e_id,e_name,e_sal,dept_id from emp2");
			impl1.setMatchColumn(4);
			impl1.execute();

			impl2.setCommand("select dept_id,dept_name from dept");
			impl2.setMatchColumn(1);
			impl2.execute();

			impl.addRowSet(impl1);
			impl.addRowSet(impl2);
			
			while(impl.next()) {
				System.out.println(impl.getString(1)+"\t"+impl.getString(2)+"\t"+impl.getString(3)+"\t\t"+impl.getString(5));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
