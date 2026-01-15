package com.cryptosoft.test;

import java.sql.SQLException;

import com.sun.rowset.CachedRowSetImpl;

public class CachedRowSetApp {

	public static void main(String[] args) {
		try (CachedRowSetImpl cachedRowSetImpl = new CachedRowSetImpl()) {
			cachedRowSetImpl.setUrl("jdbc:oracle:thin:@localhost:1521:XE");
			cachedRowSetImpl.setUsername("System");
			cachedRowSetImpl.setPassword("A@arshad123");
			cachedRowSetImpl.setCommand("SELECT EMPNO,EMPNAME,JOB,SALARY FROM EMPLOYEE");
			cachedRowSetImpl.execute();
			System.out.println("Before Modification");
			while (cachedRowSetImpl.next()) {
				System.out.print(cachedRowSetImpl.getString(1) + "\t");
				System.out.print(cachedRowSetImpl.getString(2) + "\t\t");
				System.out.print(cachedRowSetImpl.getString(3) + "\t\t\t");
				System.out.print(cachedRowSetImpl.getString(4) + "\n");
			}
			System.out.println("Stop D/B");
			Thread.sleep(120000);
			System.out.println("Start D/B");
			cachedRowSetImpl.absolute(3);
			cachedRowSetImpl.updateString(3, "keeper");
			cachedRowSetImpl.updateRow();
			Thread.sleep(120000);
			cachedRowSetImpl.acceptChanges();
			System.out.println("After Modification");
			while (cachedRowSetImpl.next()) {
				System.out.print(cachedRowSetImpl.getString(1) + "\t");
				System.out.print(cachedRowSetImpl.getString(2) + "\t\t");
				System.out.print(cachedRowSetImpl.getString(3) + "\t\t\t");
				System.out.print(cachedRowSetImpl.getString(4) + "\n");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (InterruptedException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
