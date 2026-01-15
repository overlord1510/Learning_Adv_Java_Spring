package com.cryptosoft.test;

import java.io.FileWriter;
import java.io.IOException;
import java.sql.SQLException;

import com.sun.rowset.WebRowSetImpl;

public class WebRowSetApp {

	public static void main(String[] args) {
		try (WebRowSetImpl webRowSetImpl = new WebRowSetImpl()) {

			webRowSetImpl.setUrl("jdbc:oracle:thin:@localhost:1521:XE");
			webRowSetImpl.setUsername("System");
			webRowSetImpl.setPassword("A@arshad123");

			webRowSetImpl.setCommand("select e_id,e_name,e_sal from emp2");
			webRowSetImpl.execute();

			while (webRowSetImpl.next()) {
				System.out.println(webRowSetImpl.getString(1) + "\t" + webRowSetImpl.getString(2) + "\t"
						+ webRowSetImpl.getString(3));
			}
			System.out.println("Writing to xml-->");
			try(FileWriter fileWriter = new FileWriter("student_info.xml")){
				webRowSetImpl.writeXml(fileWriter);
			}
			System.out.println("Writing to console-->");
			webRowSetImpl.writeXml(System.out);
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
