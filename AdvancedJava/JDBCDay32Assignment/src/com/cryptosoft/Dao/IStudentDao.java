package com.cryptosoft.Dao;

import com.cryptosoft.bean.Student;

public interface IStudentDao {
	public String save(Student student);

	public Student findByid(int sid);

	public String update(Student student);

	public String delete(int sid);
}
