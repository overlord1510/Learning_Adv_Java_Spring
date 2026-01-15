package com.cryptosoft.assignmentDay22;

import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Scanner;

import com.cryptosoft.factory.ConnectAndClear;

public class Selectlogic {

	private static final String SQL_SELECT_QUERY = "SELECT ID,NAME,AGE,ADDRESS,IMAGE,DOB,VIDEO,PDFRESUME,TXTRESUME FROM DAY22ASSIGNMENT WHERE ID=?";
	private static int id;
	private static String output_msg = "Data written to path : D:\\eclipse\\Aman Programs\\AdvancedJava\\BLOB_CLOB_InsertFiles";

	public static void main(String[] args) {

		Connection connection = null;
		PreparedStatement preparedStatement = null;
		ResultSet resultSet = null;

		Scanner s = null;
		InputStream inputStream = null;
		OutputStream outputStream = null;

		Reader reader = null;
		Writer writer = null;
		try {
			connection = ConnectAndClear.jdbcConnection();
			if (connection != null) {
				preparedStatement = connection.prepareStatement(SQL_SELECT_QUERY);
				if (preparedStatement != null) {
					s = new Scanner(System.in);
					System.out.print("Enter the ID of the Candidate : ");
					id = s.nextInt();
					preparedStatement.setInt(1, id);
					resultSet = preparedStatement.executeQuery();
					if (resultSet != null) {
						if (resultSet.next()) {
							System.out.println("ID\t: " + resultSet.getInt("id"));
							System.out.println("Name\t: " + resultSet.getString("name"));
							System.out.println("Age\t: " + resultSet.getInt("age"));
							System.out.println("Address\t: " + resultSet.getString("address"));
							System.out.println("D.O.B\t: "
									+ new String(new SimpleDateFormat("dd-MMM-yyyy").format(resultSet.getDate("dob"))));

							inputStream = resultSet.getBinaryStream("image");
							if (inputStream != null) {
								outputStream = new FileOutputStream(
										"D:\\eclipse\\Aman Programs\\AdvancedJava\\BLOB_CLOB_InsertFiles\\ProfilefromDB.jpg");
								if (outputStream != null) {
									int data = -1;
									while ((data = inputStream.read()) != -1)
										outputStream.write(data);
									System.out.println("Image " + output_msg);
								}
							}
							inputStream = resultSet.getBinaryStream("Video");
							if (inputStream != null) {
								outputStream = new FileOutputStream(
										"D:\\eclipse\\Aman Programs\\AdvancedJava\\BLOB_CLOB_InsertFiles\\Video_ResumefromDB.mkv");
								if (outputStream != null) {
									int data = -1;
									while ((data = inputStream.read()) != -1)
										outputStream.write(data);
									System.out.println("Video Resume " + output_msg);
								}
							}
							inputStream = resultSet.getBinaryStream("pdfresume");
							if (inputStream != null) {
								outputStream = new FileOutputStream(
										"D:\\eclipse\\Aman Programs\\AdvancedJava\\BLOB_CLOB_InsertFiles\\Pdf_ResumefromDB.pdf");
								if (outputStream != null) {
									int data = -1;
									while ((data = inputStream.read()) != -1)
										outputStream.write(data);
									System.out.println("PDF Resume " + output_msg);
								}
							}
							reader = resultSet.getCharacterStream("txtresume");
							if (reader != null) {
								writer = new FileWriter(
										"D:\\\\eclipse\\\\Aman Programs\\\\AdvancedJava\\\\BLOB_CLOB_InsertFiles\\\\Txt_ResumefromDB.txt");
								if (writer != null) {
									int data = -1;
									while ((data = reader.read()) != -1) {
										writer.write(data);
									}
									System.out.println("TXT Resume " + output_msg);
								}
							}

						} else
							System.out.println("No record Found with id : " + id);
					}
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			ConnectAndClear.closeResources(connection, preparedStatement, resultSet, inputStream, reader, writer);
		}
	}

}
