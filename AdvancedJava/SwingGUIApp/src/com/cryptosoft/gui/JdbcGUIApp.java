package com.cryptosoft.gui;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class JdbcGUIApp extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 3366058376829131837L;
	private static final String SQL_SELECT_QUERY = "SELECT SID,SNAME,SAGE,SADDRESS FROM STUDENT";
	private JPanel contentPane;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField_3;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					JdbcGUIApp frame = new JdbcGUIApp();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public JdbcGUIApp() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 578, 368);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblNewLabel = new JLabel("Student Number");
		lblNewLabel.setBounds(45, 40, 104, 25);
		contentPane.add(lblNewLabel);

		textField = new JTextField();
		textField.setBounds(159, 43, 96, 19);
		contentPane.add(textField);
		textField.setColumns(10);

		JLabel lblNewLabel_1 = new JLabel("Student Name");
		lblNewLabel_1.setBounds(45, 81, 104, 20);
		contentPane.add(lblNewLabel_1);

		JLabel lblNewLabel_2 = new JLabel("Age");
		lblNewLabel_2.setBounds(45, 121, 75, 13);
		contentPane.add(lblNewLabel_2);

		JLabel lblNewLabel_3 = new JLabel("Address");
		lblNewLabel_3.setBounds(45, 158, 75, 13);
		contentPane.add(lblNewLabel_3);

		textField_1 = new JTextField();
		textField_1.setBounds(159, 82, 96, 19);
		contentPane.add(textField_1);
		textField_1.setColumns(10);

		textField_2 = new JTextField();
		textField_2.setBounds(159, 118, 96, 19);
		contentPane.add(textField_2);
		textField_2.setColumns(10);

		textField_3 = new JTextField();
		textField_3.setBounds(159, 155, 96, 19);
		contentPane.add(textField_3);
		textField_3.setColumns(10);

		JButton btnNewButton = new JButton("First");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent ae) {
				try {
					resultSet.first();
					textField.setText(resultSet.getString(1));
					textField_1.setText(resultSet.getString(2));
					textField_2.setText(resultSet.getString(3));
					textField_3.setText(resultSet.getString(4));
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
		});
		btnNewButton.setBounds(35, 247, 85, 21);
		contentPane.add(btnNewButton);

		JButton btnNewButton_1 = new JButton("Next");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					if (!resultSet.isAfterLast() && !resultSet.isLast()) {
						resultSet.next();
						textField.setText(resultSet.getString(1));
						textField_1.setText(resultSet.getString(2));
						textField_2.setText(resultSet.getString(3));
						textField_3.setText(resultSet.getString(4));
					}

				} catch (SQLException e1) {
					e1.printStackTrace();
				}
			}
		});
		btnNewButton_1.setBounds(142, 247, 85, 21);
		contentPane.add(btnNewButton_1);

		JButton btnNewButton_2 = new JButton("Previous");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					if (resultSet.isBeforeFirst()) {

					}
					if (!resultSet.isBeforeFirst() && !resultSet.isFirst()) {
						resultSet.previous();
						textField.setText(resultSet.getString(1));
						textField_1.setText(resultSet.getString(2));
						textField_2.setText(resultSet.getString(3));
						textField_3.setText(resultSet.getString(4));
					}
				} catch (SQLException e1) {
					e1.printStackTrace();
				}
			}
		});
		btnNewButton_2.setBounds(263, 247, 85, 21);
		contentPane.add(btnNewButton_2);

		JButton btnNewButton_3 = new JButton("Last");
		btnNewButton_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					resultSet.last();
					textField.setText(resultSet.getString(1));
					textField_1.setText(resultSet.getString(2));
					textField_2.setText(resultSet.getString(3));
					textField_3.setText(resultSet.getString(4));
				} catch (SQLException e1) {
					e1.printStackTrace();
				}
			}
		});
		btnNewButton_3.setBounds(396, 247, 85, 21);
		contentPane.add(btnNewButton_3);

		jdbcCode(textField,textField_1,textField_2,textField_3);
	}

	Connection connection = null;
	PreparedStatement preparedStatement = null;
	ResultSet resultSet = null;

	private void jdbcCode(JTextField f1,JTextField f2,JTextField f3,JTextField f4) {
		System.out.println("JdbcGUIApp.jdbcCode()--> getting the connection");
		try {
			connection = DriverManager.getConnection("jdbc:mysql:///advancedjava", "root", "A@arshad123");
			if (connection != null) {
				preparedStatement = connection.prepareStatement(SQL_SELECT_QUERY, ResultSet.TYPE_SCROLL_SENSITIVE,
						ResultSet.CONCUR_UPDATABLE);
			}
			if (preparedStatement != null) {
				resultSet = preparedStatement.executeQuery();
			}
			if (resultSet != null) {
				resultSet.first();
				f1.setText(resultSet.getString(1));
				f2.setText(resultSet.getString(2));
				f3.setText(resultSet.getString(3));
				f4.setText(resultSet.getString(4));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
}
