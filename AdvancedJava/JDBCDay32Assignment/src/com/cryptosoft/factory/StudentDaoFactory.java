package com.cryptosoft.factory;

import com.cryptosoft.Dao.IStudentDao;
import com.cryptosoft.Dao.StudentDaoImp;

public class StudentDaoFactory {
	private static IStudentDao daoImp = null;
	static {
		daoImp = new StudentDaoImp();
	}

	private StudentDaoFactory() {

	}
	public static IStudentDao getStudentDao() {
		return daoImp;
	}
}
