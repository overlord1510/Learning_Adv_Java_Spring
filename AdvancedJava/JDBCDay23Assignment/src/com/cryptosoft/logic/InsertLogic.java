package com.cryptosoft.logic;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.InputStream;
import java.io.Reader;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Scanner;

/*Enter the Name :: Asfa
Enter the Date of Birth as dd-MM-yyyy :: 12-12-2002
Enter the Address :: Sugam Park
Enter the Date of Marriage as dd-MM-yyyy :: 7-7-2028
Enter the Date of Joining as dd-MM-yyyy :: 15-7-2024
Enter the path of the Candidate Picture :: D:\eclipse\Aman Programs\AdvancedJava\BLOB_CLOB_InsertFiles\download.jpg
Enter the path of the  PDF Resume :: D:\eclipse\Aman Programs\AdvancedJava\BLOB_CLOB_InsertFiles\apll.pdf
Enter the path of the Text Resume :: D:\eclipse\Aman Programs\AdvancedJava\BLOB_CLOB_InsertFiles\TXT_Resume.txt*/
import com.cryptosoft.factory.JDBCUtils;

public class InsertLogic {
	private static final String SQL_INSERT_LOGIC = "INSERT INTO assignmentday23(ID,NAME,DOB,ADDRESS,DOM,DOJ,IMAGE,PDFRESUME,TXTRESUME) VALUES(NEXTVAL('ID_DAY23ASSIGNMENT'),?,?,?,?,?,?,?,?)";

	public static void main(String[] args) {
		Connection connection = null;
		PreparedStatement preparedStatement = null;

		Scanner s = null;
		InputStream inputStream = null;
		try {
			connection = JDBCUtils.dbConnection("jdbc:postgresql:advancedjavaPg", "postgres", "asad1510");
			if (connection != null) {
				preparedStatement = connection.prepareStatement(SQL_INSERT_LOGIC);
				if (preparedStatement != null) {
					s = new Scanner(System.in);

					System.out.print("Enter the Name :: ");
					preparedStatement.setString(1, s.nextLine());

					System.out.print("Enter the Date of Birth as dd-MM-yyyy :: ");
					preparedStatement.setDate(2,
							new java.sql.Date(new SimpleDateFormat("dd-MM-yyyy").parse(s.next()).getTime()));
					s.nextLine();

					System.out.print("Enter the Address :: ");
					preparedStatement.setString(3, s.nextLine());

					System.out.print("Enter the Date of Marriage as dd-MM-yyyy :: ");
					preparedStatement.setDate(4,
							new java.sql.Date(new SimpleDateFormat("dd-MM-yyyy").parse(s.next()).getTime()));

					System.out.print("Enter the Date of Joining as dd-MM-yyyy :: ");
					preparedStatement.setDate(5,
							new java.sql.Date(new SimpleDateFormat("dd-MM-yyyy").parse(s.next()).getTime()));
					s.nextLine();

					//System.out.print("Enter the path of the Candidate Picture :: ");
					inputStream = new FileInputStream(
							"D:\\eclipse\\Aman Programs\\AdvancedJava\\BLOB_CLOB_InsertFiles\\download.jpg");
					if (inputStream != null) {
						preparedStatement.setBinaryStream(6, inputStream);
						inputStream = null;
					}

					//System.out.print("Enter the path of the  PDF Resume :: ");
					inputStream = new FileInputStream(
							"D:\\eclipse\\Aman Programs\\AdvancedJava\\BLOB_CLOB_InsertFiles\\apll.pdf");
					if (inputStream != null) {
						preparedStatement.setBinaryStream(7, inputStream);
					}

				//	System.out.print("Enter the path of the Text Resume :: ");
					Reader reader = new FileReader(
							"D:\\eclipse\\Aman Programs\\AdvancedJava\\BLOB_CLOB_InsertFiles\\TXT_Resume.txt");
					s.close();
					if (reader != null) {
						preparedStatement.setCharacterStream(8, reader);
					}
					int rowAffected = preparedStatement.executeUpdate();
					if (rowAffected == 0) {
						System.out.println("Insertion Failed");
					} else {
						System.out.println("No of Rows Affected :: " + rowAffected);
					}
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (ParseException e) {
			e.printStackTrace();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				JDBCUtils.closeResources(connection, null, preparedStatement, null);
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}
}
