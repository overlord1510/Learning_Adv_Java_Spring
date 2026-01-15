package com.cryptosoft.test;

import java.sql.SQLException;

import com.sun.rowset.JdbcRowSetImpl;

public class JdbcRowSetApp {

	public static void main(String[] args) {
		try (JdbcRowSetImpl rowSet = new JdbcRowSetImpl()) {
			rowSet.setUrl("jdbc:mysql:///advancedjava");
			rowSet.setUsername("root");
			rowSet.setPassword("A@arshad123");
			rowSet.setCommand("Select * from student");
			rowSet.execute();
			System.out.println("Forward :: ");
			while (rowSet.next()) {
				System.out.print(rowSet.getString(1)+"\t");
				System.out.print(rowSet.getString(2)+"\t");
				System.out.print(rowSet.getString(3)+"\t");
				System.out.print(rowSet.getString(4)+"\t\n");
			}
			System.out.println("\nBackward :: ");
			while (rowSet.previous()) {
				System.out.print(rowSet.getString(1)+"\t");
				System.out.print(rowSet.getString(2)+"\t");
				System.out.print(rowSet.getString(3)+"\t");
				System.out.print(rowSet.getString(4)+"\t\n");
			}
			System.out.println("\nUpdated");
			rowSet.absolute(3);
			rowSet.updateInt(3,27);
			rowSet.updateRow();
			System.out.print(rowSet.getString(1)+"\t");
			System.out.print(rowSet.getString(2)+"\t");
			System.out.print(rowSet.getString(3)+"\t");
			System.out.print(rowSet.getString(4)+"\t\n");
			
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
