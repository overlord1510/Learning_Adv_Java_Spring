package com.cryptosoft.factory;

import com.cryptosoft.service.IStudentService;
import com.cryptosoft.service.StudentServiceImpl;

public class StudentServiceFactory {
	private static IStudentService studentService = null;
	static {
		studentService = new StudentServiceImpl();
	}

	private StudentServiceFactory() {

	}

	public static IStudentService getStudentService() {
		return studentService;
	}
}
