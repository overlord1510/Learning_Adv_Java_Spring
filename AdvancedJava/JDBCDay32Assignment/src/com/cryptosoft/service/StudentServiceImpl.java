package com.cryptosoft.service;

import com.cryptosoft.Dao.IStudentDao;
import com.cryptosoft.bean.Student;
import com.cryptosoft.factory.StudentDaoFactory;

public class StudentServiceImpl implements IStudentService {
	IStudentDao dao = null;

	@Override
	public String save(Student student) {
		dao = StudentDaoFactory.getStudentDao();
		return dao.save(student);
	}

	@Override
	public Student findByid(int sid) {
		dao = StudentDaoFactory.getStudentDao();
		return dao.findByid(sid);
	}

	@Override
	public String update(Student student) {
		dao=StudentDaoFactory.getStudentDao();
		return dao.update(student);
	}

	@Override
	public String delete(int sid) {
		dao = StudentDaoFactory.getStudentDao();
		return dao.delete(sid);
	}

}
