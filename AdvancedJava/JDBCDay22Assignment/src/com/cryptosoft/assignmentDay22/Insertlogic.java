package com.cryptosoft.assignmentDay22;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.InputStream;
import java.io.Reader;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Scanner;

import com.cryptosoft.factory.ConnectAndClear;

public class Insertlogic {

	private static final String SQL_INSERT_QUERY = "INSERT INTO DAY22ASSIGNMENT (ID,NAME,AGE,ADDRESS,IMAGE,DOB,VIDEO,PDFRESUME,TXTRESUME) VALUES(DAY22ASSIGNMENTSEQ.NEXTVAL,?,?,?,?,?,?,?,?)";

	public static void main(String[] args) {

		Connection connection = null;
		PreparedStatement preparedStatement = null;

		InputStream inputStream = null;
		Reader reader = null;
		Scanner s = null;
		try {
			connection = ConnectAndClear.jdbcConnection();
			if (connection != null) {
				preparedStatement = connection.prepareStatement(SQL_INSERT_QUERY);
				if (preparedStatement != null) {
					s = new Scanner(System.in);

					System.out.print("Enter the Name : ");
					preparedStatement.setString(1, s.nextLine());

					System.out.print("Enter the Age : ");
					preparedStatement.setInt(2, s.nextInt());
					s.nextLine();

					System.out.print("Enter the Adress : ");
					preparedStatement.setString(3, s.nextLine());

					System.out.print("Enter the path for thr image : ");
					inputStream = new FileInputStream(s.nextLine());
					if (inputStream != null) {
						preparedStatement.setBinaryStream(4, inputStream);
					}

					System.out.print("Enter the Date of Birth as [dd-MM-yyyy]: ");
					preparedStatement.setDate(5,
							new java.sql.Date(new SimpleDateFormat("dd-MM-yyyy").parse(s.next()).getTime()));
					s.nextLine();

					System.out.print("Enter the path to Video Resume : ");
					inputStream = new FileInputStream(s.nextLine());
					if (inputStream != null) {
						preparedStatement.setBinaryStream(6, inputStream);
					}

					System.out.print("Enter the path to PDF Resume : ");
					inputStream = new FileInputStream(s.nextLine());
					if (inputStream != null) {
						preparedStatement.setBinaryStream(7, inputStream);
					}

					System.out.print("Enter the path to TXT Resume : ");
					reader = new FileReader(s.nextLine());

					s.close();

					if (reader != null) {
						preparedStatement.setCharacterStream(8, reader);
					}
					int rowAffected = preparedStatement.executeUpdate();
					if (rowAffected >= 1) {
						System.out.println("No of Rows Affected : " + rowAffected);
					} else {
						System.out.println("Insert Failed");
					}
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			ConnectAndClear.closeResources(connection, preparedStatement, null, inputStream, reader, null);
		}
	}
}
