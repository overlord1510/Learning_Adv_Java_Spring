package com.cryptosoft.logic;

import java.io.FileNotFoundException;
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
import java.util.Date;
import java.util.Scanner;

import org.apache.commons.io.IOUtils;

import com.cryptosoft.factory.JDBCUtils;

public class SelectLogic {

	private static final String SQL_SELECT_LOGIC = "SELECT NAME,DOB,ADDRESS,DOM,DOJ,IMAGE,PDFRESUME,TXTRESUME FROM ASSIGNMENTDAY23 WHERE ID =?";
	private static final String MSG = " Data Written to :: D:\\eclipse\\Aman Programs\\AdvancedJava\\BLOB_CLOB_InsertFiles";
	private static final String PATH = "D:\\eclipse\\Aman Programs\\AdvancedJava\\BLOB_CLOB_InsertFiles\\";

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
			connection = JDBCUtils.dbConnection("jdbc:postgresql:advancedjavaPg", "postgres", "asad1510");
			if (connection != null) {
				preparedStatement = connection.prepareStatement(SQL_SELECT_LOGIC);
				if (preparedStatement != null) {
					s = new Scanner(System.in);
					System.out.print("Enter the ID :: ");
					preparedStatement.setInt(1, s.nextInt());
					s.close();
					resultSet = preparedStatement.executeQuery();
					if (resultSet != null) {
						if (resultSet.next()) {
							System.out.println("Name :: " + resultSet.getString("name"));
							System.out.println("Date of Birth :: "
									+ new SimpleDateFormat("MMM-dd-yyyy").format(resultSet.getDate("dob")));
							System.out.println(
									"Age :: " + (int) ((new Date().getTime() - resultSet.getDate("dob").getTime())
											/ (365.2 * 24 * 60 * 60 * 1000)));
							System.out.println("Date of Marriage :: "
									+ new SimpleDateFormat("MMM-dd-yyyy").format(resultSet.getDate("dom")));
							System.out.println("Date of Joining :: "
									+ new SimpleDateFormat("MMM-dd-yyyy").format(resultSet.getDate("doj")));
							inputStream = resultSet.getBinaryStream("image");
							if (inputStream != null) {
								outputStream = new FileOutputStream(PATH + "Imagefrompostgres.jpg");
								if (outputStream != null) {
									IOUtils.copy(inputStream, outputStream);
									System.out.println("Image" + MSG);
									inputStream = null;
									outputStream = null;
								}
							}

							inputStream = resultSet.getBinaryStream("pdfresume");
							if (inputStream != null) {
								outputStream = new FileOutputStream(PATH + "PDF_ResumeformPG.pdf");
								if (outputStream != null) {
									IOUtils.copy(inputStream, outputStream);
									System.out.println("PDF Resume" + MSG);
								}
							}
							reader = resultSet.getCharacterStream("txtresume");
							if (reader != null) {
								writer = new FileWriter(PATH + "Txt_ResumeFromPG.txt");
								if (writer != null) {
									IOUtils.copy(reader, writer);
									System.out.println("Text Resume" + MSG);
								}
							}
						} else {
							System.out.println("ENTERED ID NOT FOUND PLEASE TRY AGAIN");
						}
					}
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (writer != null) {
				try {
					writer.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			if (reader != null) {
				try {
					reader.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			if (outputStream != null) {
				try {
					outputStream.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			if (inputStream != null) {
				try {
					inputStream.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			try {
				JDBCUtils.closeResources(connection, null, preparedStatement, resultSet);
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

}
