package com.cryptosoft.Dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.cryptosoft.bean.Student;
import com.cryptosoft.factory.JdbcUtils;

public class StudentDaoImp implements IStudentDao {
	private static String URL = "jdbc:oracle:thin:@localhost:1521:XE", USER = "System", PASSWORD = "A@arshad123";
	private static String message = null;

	@Override
	public String save(Student student) {

		try {

			Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
			if (connection != null) {
				PreparedStatement preparedStatement = connection
						.prepareStatement("INSERT INTO STUDENTLAYERED(S_NO,S_NAME,S_AGE,S_ADDRESS)VALUES(?,?,?,?)");
				if (preparedStatement != null) {
					preparedStatement.setInt(1, student.getSid());
					preparedStatement.setString(2, student.getSname());
					preparedStatement.setInt(3, student.getSage());
					preparedStatement.setString(4, student.getSaddress());
					int rowAffected = preparedStatement.executeUpdate();
					if (rowAffected == 0) {
						message = "failure";
					} else {
						message = "success";
					}
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return message;
	}

	@Override
	public Student findByid(int sid) {
		Student stud = null;
		try (Connection connection = JdbcUtils.getConnection(URL, USER, PASSWORD)) {
			if (connection != null) {
				try (PreparedStatement preparedStatement = connection
						.prepareStatement("select s_no, s_name,s_age,s_address from STUDENTLAYERED where s_no=?")) {
					if (preparedStatement != null) {
						preparedStatement.setInt(1, sid);
						try (ResultSet resultSet = preparedStatement.executeQuery()) {
							if (resultSet != null) {
								if (resultSet.next()) {
									stud = new Student();
									stud.setSid(resultSet.getInt("s_no"));
									stud.setSname(resultSet.getString("s_name"));
									stud.setSage(resultSet.getInt("s_age"));
									stud.setSaddress(resultSet.getString("s_address"));
								}
							}
						}
					}
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return stud;
	}

	@Override
	public String update(Student student) {
		boolean check=true;
		try (Connection connection = JdbcUtils.getConnection(URL, USER, PASSWORD)) {
			if (connection != null) {
				try (PreparedStatement preparedStatement = connection
						.prepareStatement("UPDATE STUDENTLAYERED SET S_NAME=?,S_AGE=?,S_ADDRESS=? WHERE S_NO=?")) {
					if (preparedStatement != null) {
						preparedStatement.setString(1, student.getSname());
						preparedStatement.setInt(2, student.getSage());
						preparedStatement.setString(3, student.getSaddress());
						preparedStatement.setInt(4, student.getSid());
						int rowAffected=preparedStatement.executeUpdate();
						if (rowAffected==0) {
							check=false;
						}
					}
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return (check)?"SUCCESSFULLY UPDATED":"UPDATION FAILED";
	}

	@Override
	public String delete(int sid) {
		boolean check = false;
		try (Connection connection = JdbcUtils.getConnection(URL, USER, PASSWORD)) {
			if (connection != null) {
				try (PreparedStatement preparedStatement = connection
						.prepareStatement("DELETE FROM STUDENTLAYERED WHERE S_NO=?")) {
					if (preparedStatement != null) {
						preparedStatement.setInt(1, sid);
						int rowAffected = preparedStatement.executeUpdate();
						if (rowAffected == 1) {
							check = true;
						}
					}
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return (check) ? "RECORD DELETED SUCCESSFULLY" : "RECORD NOT FOUND";
	}

}
