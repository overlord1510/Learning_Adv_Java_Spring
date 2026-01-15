package com.cryptosoft.controller;

import java.util.Scanner;

import com.cryptosoft.bean.Student;
import com.cryptosoft.factory.StudentServiceFactory;
import com.cryptosoft.service.IStudentService;

public class ControllerApp {

	private static Scanner s = new Scanner(System.in);

	public static void main(String[] args) {

		IStudentService iStudentService = null;
		if (s != null) {
			while (true) {
				System.out.println("ENTER YOUR CHOICE ::\n1.CREATE\t2.READ\t3.UPDATE\t4.DELETE\t5.EXIT");
				int ch = s.nextInt();
				switch (ch) {
				case 1:
					Student student = new Student();
					System.out.print("\nENTER STUDENT ID :: ");
					student.setSid(s.nextInt());
					s.nextLine();
					System.out.print("ENTER STUDENT NAME :: ");
					student.setSname(s.nextLine().toUpperCase());
					System.out.print("ENTER STUDENT AGE :: ");
					student.setSage(s.nextInt());
					s.nextLine();
					System.out.print("ENTER STUDENT ADDRESS :: ");
					student.setSaddress(s.nextLine().toUpperCase());
					iStudentService = StudentServiceFactory.getStudentService();
					if (iStudentService.save(student).equalsIgnoreCase("success")) {
						System.out.println("\nRECORD INSERTED SUCCESSFULLY\n");
					} else {
						System.out.println("\nINSERTION FAILURE\n");
					}
					iStudentService = null;
					break;
				case 2:
					System.out.print("ENTER THE STUDENT ID :: ");
					iStudentService = StudentServiceFactory.getStudentService();
					student = iStudentService.findByid(s.nextInt());
					if (student != null) {
						System.out.println("\n" + student.toString());
					} else
						System.out.println("NOT FOUND");
					break;
				case 3:
					System.out.print("ENTER THE STUDENT ID :: ");
					iStudentService = StudentServiceFactory.getStudentService();
					student = iStudentService.findByid(s.nextInt());
					if (student != null) {
						System.out.println("\n" + student.toString());
						System.out.println("WANT TO UPDATE?[YES|NO] ");
						if (s.next().equalsIgnoreCase("no")) {
							break;
						}
						Student tempStu = new Student();
						System.out.println("WANT TO UPDATE NAME?[YES|NO]");
						if (s.next().equalsIgnoreCase("yes")) {
							s.nextLine();
							System.out.println("ENTER THE NEW NAME :: ");
							tempStu.setSname(s.nextLine());
							if (!student.getSname().equals(tempStu.getSname())) {
								student.setSname(tempStu.getSname());
							}
						}
						System.out.println("WANT TO UPDATE AGE?[YES|NO]");
						if (s.next().equalsIgnoreCase("yes")) {
							System.out.print("ENTER THE NEW AGE :: ");
							tempStu.setSage(s.nextInt());
							s.nextLine();
							if (student.getSage() != (tempStu.getSage())) {
								student.setSage(tempStu.getSage());
							}
						}
						System.out.println("WANT TO UPDATE ADDRESS?[YES|NO]");
						if (s.next().equalsIgnoreCase("yes")) {
							s.nextLine();
							System.out.print("ENTER THE NEW ADDRESS :: ");
							tempStu.setSaddress(s.nextLine());
							if (!student.getSaddress().equals(tempStu.getSaddress())) {
								student.setSaddress(tempStu.getSaddress());
							}
						}
						iStudentService = StudentServiceFactory.getStudentService();
						System.out.println(iStudentService.update(student));
					} else
						System.out.println("NOT FOUND");
					break;
				case 4:
					System.out.print("ENTER THE STUDENT ID :: ");
					iStudentService = StudentServiceFactory.getStudentService();
					System.out.println(iStudentService.delete(s.nextInt()));
					break;
				case 5:
					s.close();
					System.out.println("THANKYOU FOR USING OUR APPLICATION");
					System.exit(0);
					break;
				default:
					System.out.println("INVALID CHOICE !!! TRY AGAIN");
					break;
				}
			}
		}
	}

}
