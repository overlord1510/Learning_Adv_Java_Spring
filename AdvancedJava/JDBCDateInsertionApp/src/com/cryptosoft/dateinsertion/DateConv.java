package com.cryptosoft.dateinsertion;

import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class DateConv {

	public static void main(String[] args) {
		String date = "12/12/2002";
		String pattern = "dd/MM/yyyy";
		java.util.Date uDob = null;
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
		try {
			uDob = simpleDateFormat.parse(date);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		Date sqlDob= new Date(uDob.getTime());
		System.out.println(date);
		System.out.println(uDob);
		System.out.println(sqlDob);
	}

}
