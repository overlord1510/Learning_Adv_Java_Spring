package com.cryptosoft.service;

import com.cryptosoft.bean.Student;

public interface IStudentService {
	public String save(Student student);

	public Student findByid(int sid);

	public String update(Student student);

	public String delete(int sid);
}
