package com.AMS.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Date {
	public static String getDate() {
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd");
		LocalDateTime date = LocalDateTime.now();
		String today = dtf.format(date);

		return today;
	}
}
